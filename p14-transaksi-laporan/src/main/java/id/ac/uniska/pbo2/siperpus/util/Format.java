package id.ac.uniska.pbo2.siperpus.util;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Locale;

/** Format tampilan tanggal dan rupiah. */
public final class Format {
    private static final DateTimeFormatter TANGGAL =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final NumberFormat ANGKA =
            NumberFormat.getIntegerInstance(Locale.forLanguageTag("id-ID"));
    private Format() { }
    public static String tanggal(LocalDate tanggal) { return tanggal == null ? "" : TANGGAL.format(tanggal); }
    public static LocalDate parseTanggal(String teks) { return LocalDate.parse(teks.trim(), TANGGAL); }
    public static String rupiah(long nilai) { return "Rp" + ANGKA.format(nilai); }
}
