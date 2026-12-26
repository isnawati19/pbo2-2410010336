package id.ac.uniska.pbo2.siperpus.view;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import id.ac.uniska.pbo2.siperpus.model.Buku;

public class BukuTableModel extends AbstractTableModel {
    private static final String[] KOLOM = {"Kode", "Judul", "Pengarang", "Stok"};
    private static final Class<?>[] TIPE = {String.class, String.class, String.class, Integer.class};
    private List<Buku> data = new ArrayList<>();
    private LocalDate acuan = LocalDate.now();
    public void setData(List<Buku> baru, LocalDate tanggal) {
        data = new ArrayList<>(baru);
        acuan = tanggal;
        fireTableDataChanged();
    }
    public Buku ambil(int baris) { return data.get(baris); }
    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return KOLOM.length; }
    @Override public String getColumnName(int k) { return KOLOM[k]; }
    @Override public Class<?> getColumnClass(int k) { return TIPE[k]; }
    @Override public Object getValueAt(int b, int k) {
        Buku x = data.get(b);
        return switch (k) {
            case 0 -> x.kode();
            case 1 -> x.judul();
            case 2 -> x.pengarang();
            default -> x.stok();
        };
    }
}
