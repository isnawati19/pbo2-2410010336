package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.List;

/** Daftar operasi data buku yang dibutuhkan aplikasi. Tidak ada detail SQL di sini. */
public interface BukuDao {

    /** Seluruh buku, terurut berdasarkan kode. */
    List<Buku> semua();

    /** Buku yang kode, judul, atau penulisnya memuat kata kunci. */
    List<Buku> cari(String kataKunci);

    /** Buku dengan id tertentu, atau null jika tidak ada. */
    Buku cariId(int id);

    /** Buku dengan kode tertentu, atau null jika tidak ada. */
    Buku cariKode(String kode);

    /** Menyimpan buku baru dan mengembalikan salinannya yang sudah memiliki id. */
    Buku tambah(Buku buku);

    /** Mengubah buku berdasarkan id. */
    void ubah(Buku buku);

    /** Menghapus buku berdasarkan id. */
    void hapus(int id);
}
