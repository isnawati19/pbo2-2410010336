package id.ac.uniska.pbo2.siperpus.dao.memori;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.model.Anggota;

public class AnggotaDaoMemori implements AnggotaDao {
    private final Map<Integer, Anggota> data = new LinkedHashMap<>();
    private int nomor;
    @Override public List<Anggota> semua() { return new ArrayList<>(data.values()); }
    @Override public Anggota cariId(int id) { return data.get(id); }
    @Override public Anggota tambah(Anggota x) {
        Anggota baru = x.denganId(++nomor);
        data.put(nomor, baru);
        return baru;
    }
    @Override public void ubah(Anggota x) { data.put(x.id(), x); }
    @Override public void hapus(int id) { data.remove(id); }
}
