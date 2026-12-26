package id.ac.uniska.pbo2.siperpus.dao.memori;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.model.Buku;

public class BukuDaoMemori implements BukuDao {
    private final Map<Integer, Buku> data = new LinkedHashMap<>();
    private int nomor;
    @Override public List<Buku> semua() { return new ArrayList<>(data.values()); }
    @Override public Buku cariId(int id) { return data.get(id); }
    @Override public Buku tambah(Buku x) {
        Buku baru = x.denganId(++nomor);
        data.put(nomor, baru);
        return baru;
    }
    @Override public void ubah(Buku x) { data.put(x.id(), x); }
    @Override public void hapus(int id) { data.remove(id); }
}
