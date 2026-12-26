package id.ac.uniska.pbo2.siperpus.util;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import org.junit.jupiter.api.io.TempDir;

class EksporCsvTest {
    @Test void nilaiBiasaTidakDiberiTandaPetik() {
        assertEquals("Pro Git", EksporCsv.sel("Pro Git"));
        assertEquals("3000", EksporCsv.sel(3000L));
        assertEquals("", EksporCsv.sel(null));
    }
    @Test void nilaiBerisiPemisahAtauPetikDibungkus() {
        assertEquals("\"Java; edisi 2\"", EksporCsv.sel("Java; edisi 2"));
        assertEquals("\"Buku \"\"Baru\"\"\"", EksporCsv.sel("Buku \"Baru\""));
    }
    @Test void menulisJudulDanIsiTabel(@TempDir Path folder) throws IOException {
        DefaultTableModel model = new DefaultTableModel(new Object[] {"Judul", "Denda"}, 0);
        model.addRow(new Object[] {"Don't Make Me Think", 3000L});
        model.addRow(new Object[] {"Java; edisi 2", 0L});
        Path file = folder.resolve("laporan.csv");
        EksporCsv.tulis(model, file);
        String isi = Files.readString(file, StandardCharsets.UTF_8);
        assertTrue(isi.startsWith("\uFEFF"), "file diawali penanda UTF-8");
        assertEquals(List.of("Judul;Denda", "Don't Make Me Think;3000", "\"Java; edisi 2\";0"),
                isi.substring(1).lines().toList());
    }
}
