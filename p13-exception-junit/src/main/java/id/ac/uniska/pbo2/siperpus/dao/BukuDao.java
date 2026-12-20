package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.List;

/** Kontrak akses data buku (disalin dari proyek Pertemuan 10). */
public interface BukuDao {

    List<Buku> semua();

    /** Buku yang kode, judul, atau pengarangnya mengandung kata kunci. */
    List<Buku> cari(String kataKunci);

    /** Mengembalikan null jika tidak ditemukan. */
    Buku cariId(int id);

    /** Menyimpan buku baru dan mengembalikan buku dengan id yang sudah terisi. */
    Buku tambah(Buku buku);

    void ubah(Buku buku);

    void hapus(int id);
}
