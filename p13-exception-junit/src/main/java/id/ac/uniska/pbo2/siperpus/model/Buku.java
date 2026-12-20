package id.ac.uniska.pbo2.siperpus.model;

/** Data buku perpustakaan (disalin dari proyek Pertemuan 10). */
public record Buku(int id, String kode, String judul, String pengarang, int tahun, int stok) {

    public Buku denganId(int idBaru) {
        return new Buku(idBaru, kode, judul, pengarang, tahun, stok);
    }

    public Buku denganStok(int stokBaru) {
        return new Buku(id, kode, judul, pengarang, tahun, stokBaru);
    }
}
