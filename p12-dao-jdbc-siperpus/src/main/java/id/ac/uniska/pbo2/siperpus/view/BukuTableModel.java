package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Model tabel untuk JTable yang menampilkan daftar Buku. */
public class BukuTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {"Kode", "Judul", "Penulis", "Tahun", "Stok"};

    private List<Buku> data = new ArrayList<>();

    public void setData(List<Buku> dataBaru) {
        this.data = new ArrayList<>(dataBaru);
        fireTableDataChanged();
    }

    public Buku getBuku(int baris) {
        return data.get(baris);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return KOLOM[kolom];
    }

    @Override
    public Class<?> getColumnClass(int kolom) {
        return kolom >= 3 ? Integer.class : String.class;
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        Buku b = data.get(baris);
        return switch (kolom) {
            case 0 -> b.kode();
            case 1 -> b.judul();
            case 2 -> b.penulis();
            case 3 -> b.tahun();
            case 4 -> b.stok();
            default -> null;
        };
    }
}
