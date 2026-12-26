package id.ac.uniska.pbo2.siperpus.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import id.ac.uniska.pbo2.siperpus.dao.memori.AnggotaDaoMemori;
import id.ac.uniska.pbo2.siperpus.dao.memori.BukuDaoMemori;
import id.ac.uniska.pbo2.siperpus.dao.memori.PeminjamanDaoMemori;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import id.ac.uniska.pbo2.siperpus.model.Peminjaman;

class PeminjamanServiceTest {
    private final LocalDate tgl = LocalDate.of(2026, 9, 1);
    private BukuDaoMemori bukuDao;
    private PeminjamanService service;
    private int anggota;
    private int buku;

    @BeforeEach
    void siapkan() {
        bukuDao = new BukuDaoMemori();
        AnggotaDaoMemori anggotaDao = new AnggotaDaoMemori();
        service = new PeminjamanService(bukuDao, anggotaDao, new PeminjamanDaoMemori());
        anggota = anggotaDao.tambah(new Anggota(0, "2410010001", "Siti")).id();
        buku = bukuDao.tambah(new Buku(0, "PBO-001", "Core Java", "Horstmann", 5)).id();
    }
    @Test void pinjamMengurangiStok() {
        Peminjaman p = service.pinjam(anggota, buku, tgl);
        assertEquals(tgl.plusDays(7), p.jatuhTempo());
        assertEquals(4, bukuDao.cariId(buku).stok());
    }
    @Test void stokHabisDitolak() {
        bukuDao.ubah(bukuDao.cariId(buku).denganStok(0));
        assertThrows(AturanPeminjamanException.class, () -> service.pinjam(anggota, buku, tgl));
    }
    @Test void pinjamanKeempatDitolak() {
        for (int i = 0; i < 3; i++) {
            service.pinjam(anggota, buku, tgl);
        }
        assertThrows(AturanPeminjamanException.class, () -> service.pinjam(anggota, buku, tgl));
        assertEquals(2, bukuDao.cariId(buku).stok());
    }
    @Test void anggotaTidakAdaDitolak() {
        assertThrows(AturanPeminjamanException.class, () -> service.pinjam(99, buku, tgl));
    }
    @Test void tepatWaktuTanpaDenda() {
        int id = service.pinjam(anggota, buku, tgl).id();
        assertEquals(0, service.kembalikan(id, tgl.plusDays(7)));
        assertEquals(5, bukuDao.cariId(buku).stok());
    }
    @Test void terlambatTigaHariDidenda() {
        int id = service.pinjam(anggota, buku, tgl).id();
        assertEquals(3000, service.kembalikan(id, tgl.plusDays(10)));
    }
    @Test void kembalikanDuaKaliDitolak() {
        int id = service.pinjam(anggota, buku, tgl).id();
        service.kembalikan(id, tgl);
        assertThrows(AturanPeminjamanException.class, () -> service.kembalikan(id, tgl));
    }
    @Test void tanggalSebelumPinjamDitolak() {
        int id = service.pinjam(anggota, buku, tgl).id();
        assertThrows(AturanPeminjamanException.class, () -> service.kembalikan(id, tgl.minusDays(1)));
    }
}
