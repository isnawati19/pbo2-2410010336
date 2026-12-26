package id.ac.uniska.pbo2.siperpus.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import id.ac.uniska.pbo2.siperpus.model.Peminjaman;

/** Seluruh aturan stok, batas pinjam, dan denda ada di sini. */
public class PeminjamanService {
    public static final int LAMA_PINJAM_HARI = 7;
    public static final int BATAS_PINJAM = 3;
    public static final long DENDA_PER_HARI = 1000;
    private final BukuDao bukuDao;
    private final AnggotaDao anggotaDao;
    private final PeminjamanDao peminjamanDao;

    public PeminjamanService(BukuDao bukuDao, AnggotaDao anggotaDao, PeminjamanDao peminjamanDao) {
        this.bukuDao = bukuDao;
        this.anggotaDao = anggotaDao;
        this.peminjamanDao = peminjamanDao;
    }

    public Peminjaman pinjam(int anggotaId, int bukuId, LocalDate tanggal) {
        if (anggotaDao.cariId(anggotaId) == null) {
            throw new AturanPeminjamanException("Anggota tidak ditemukan.");
        }
        Buku buku = bukuDao.cariId(bukuId);
        if (buku == null) {
            throw new AturanPeminjamanException("Buku tidak ditemukan.");
        }
        if (buku.stok() <= 0) {
            throw new AturanPeminjamanException("Stok buku habis.");
        }
        if (peminjamanDao.jumlahAktif(anggotaId) >= BATAS_PINJAM) {
            throw new AturanPeminjamanException("Anggota sudah meminjam " + BATAS_PINJAM + " buku.");
        }
        Peminjaman p = peminjamanDao.tambah(new Peminjaman(0, anggotaId, bukuId, tanggal,
                tanggal.plusDays(LAMA_PINJAM_HARI), null, 0));
        bukuDao.ubah(buku.denganStok(buku.stok() - 1));
        return p;
    }

    public long kembalikan(int idPeminjaman, LocalDate tanggal) {
        Peminjaman p = peminjamanDao.cariId(idPeminjaman);
        if (p == null) {
            throw new AturanPeminjamanException("Data peminjaman tidak ditemukan.");
        }
        if (p.tanggalKembali() != null) {
            throw new AturanPeminjamanException("Buku sudah dikembalikan.");
        }
        if (tanggal.isBefore(p.tanggalPinjam())) {
            throw new AturanPeminjamanException("Tanggal kembali tidak boleh sebelum tanggal pinjam.");
        }
        long denda = Math.max(0, ChronoUnit.DAYS.between(p.jatuhTempo(), tanggal)) * DENDA_PER_HARI;
        peminjamanDao.ubah(p.dikembalikan(tanggal, denda));
        Buku buku = bukuDao.cariId(p.bukuId());
        bukuDao.ubah(buku.denganStok(buku.stok() + 1));
        return denda;
    }
}
