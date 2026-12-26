package id.ac.uniska.pbo2.siperpus.util;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

class FormatTest {
    @Test void tanggalDiformat() {
        assertEquals("01/12/2026", Format.tanggal(LocalDate.of(2026, 12, 1)));
        assertEquals("", Format.tanggal(null));
    }
    @Test void tanggalTidakAdaDitolak() {
        assertThrows(DateTimeParseException.class, () -> Format.parseTanggal("31/02/2026"));
    }
    @Test void rupiahBertitik() { assertEquals("Rp125.000", Format.rupiah(125000)); }
}
