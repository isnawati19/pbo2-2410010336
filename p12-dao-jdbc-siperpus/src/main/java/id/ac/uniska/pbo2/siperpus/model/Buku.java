package id.ac.uniska.pbo2.siperpus.model;

/**
 * Model data buku. Object bersifat immutable; id bernilai 0 untuk buku yang belum disimpan.
 */
public record Buku(int id, String kode, String judul, String penulis, int tahun, int stok) {

    /** Membuat salinan buku dengan id baru (dipakai setelah INSERT membaca id dari database). */
    public Buku denganId(int idBaru) {
        return new Buku(idBaru, kode, judul, penulis, tahun, stok);
    }
}
