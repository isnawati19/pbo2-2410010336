package id.ac.uniska.pbo2.siperpus.util;


public final class Validator {
    private Validator() { }
    public static boolean kosong(String teks) { return teks == null || teks.isBlank(); }
    public static boolean npmValid(String npm) { return npm != null && npm.matches("\\d{10}"); }
    /** Stok berupa bilangan bulat 0 sampai 999. */
    public static boolean stokValid(String teks) { return teks != null && teks.matches("\\d{1,3}"); }
}
