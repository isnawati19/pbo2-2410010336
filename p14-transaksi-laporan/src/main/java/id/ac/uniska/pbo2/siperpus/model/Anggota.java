package id.ac.uniska.pbo2.siperpus.model;


public record Anggota(int id, String npm, String nama) {
    public Anggota denganId(int baru) { return new Anggota(baru, npm, nama); }
}
