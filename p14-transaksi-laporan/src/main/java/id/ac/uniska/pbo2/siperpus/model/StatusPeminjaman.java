package id.ac.uniska.pbo2.siperpus.model;


public enum StatusPeminjaman {
    SEMUA("Semua status"), BELUM_KEMBALI("Belum kembali"),
    TERLAMBAT("Terlambat"), SUDAH_KEMBALI("Sudah kembali");
    private final String label;
    StatusPeminjaman(String label) { this.label = label; }
    @Override
    public String toString() { return label; }
}
