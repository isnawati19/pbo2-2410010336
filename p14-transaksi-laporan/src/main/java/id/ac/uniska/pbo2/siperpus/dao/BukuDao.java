package id.ac.uniska.pbo2.siperpus.dao;

import java.util.List;
import id.ac.uniska.pbo2.siperpus.model.Buku;

public interface BukuDao {
    List<Buku> semua();
    Buku cariId(int id);
    Buku tambah(Buku data);
    void ubah(Buku data);
    void hapus(int id);
}
