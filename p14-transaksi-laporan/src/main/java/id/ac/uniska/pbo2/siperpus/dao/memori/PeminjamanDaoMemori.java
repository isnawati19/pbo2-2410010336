package id.ac.uniska.pbo2.siperpus.dao.memori;

import java.util.LinkedHashMap;
import java.util.Map;
import id.ac.uniska.pbo2.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.siperpus.model.Peminjaman;

public class PeminjamanDaoMemori implements PeminjamanDao {
    private final Map<Integer, Peminjaman> data = new LinkedHashMap<>();
    private int nomor;
    @Override public Peminjaman tambah(Peminjaman p) {
        Peminjaman baru = p.denganId(++nomor);
        data.put(nomor, baru);
        return baru;
    }
    @Override public Peminjaman cariId(int id) { return data.get(id); }
    @Override public void ubah(Peminjaman p) { data.put(p.id(), p); }
    @Override public int jumlahAktif(int anggotaId) {
        return (int) data.values().stream()
                .filter(p -> p.anggotaId() == anggotaId && p.tanggalKembali() == null).count();
    }
}
