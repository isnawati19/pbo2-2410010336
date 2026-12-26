package id.ac.uniska.pbo2.siperpus.dao;

import java.util.List;
import id.ac.uniska.pbo2.siperpus.model.Anggota;

public interface AnggotaDao {
    List<Anggota> semua();
    Anggota cariId(int id);
    Anggota tambah(Anggota data);
    void ubah(Anggota data);
    void hapus(int id);
}
