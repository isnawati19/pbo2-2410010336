package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Peminjaman;

public interface PeminjamanDao {
    Peminjaman tambah(Peminjaman p);
    Peminjaman cariId(int id);
    void ubah(Peminjaman p);
    int jumlahAktif(int anggotaId);
}
