package id.ac.uniska.pbo2.siperpus.model;


public record Buku(int id, String kode, String judul, String pengarang, int stok) {
    public Buku denganId(int baru) { return new Buku(baru, kode, judul, pengarang, stok); }
    public Buku denganStok(int baru) { return new Buku(id, kode, judul, pengarang, baru); }
}
