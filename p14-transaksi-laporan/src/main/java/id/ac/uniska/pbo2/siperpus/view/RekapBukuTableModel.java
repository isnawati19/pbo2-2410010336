package id.ac.uniska.pbo2.siperpus.view;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;

public class RekapBukuTableModel extends AbstractTableModel {
    private static final String[] KOLOM = {"Kode", "Judul", "Jumlah Dipinjam", "Total Denda"};
    private static final Class<?>[] TIPE = {String.class, String.class, Integer.class, Long.class};
    private List<RekapBuku> data = new ArrayList<>();
    private LocalDate acuan = LocalDate.now();
    public void setData(List<RekapBuku> baru, LocalDate tanggal) {
        data = new ArrayList<>(baru);
        acuan = tanggal;
        fireTableDataChanged();
    }
    public RekapBuku ambil(int baris) { return data.get(baris); }
    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return KOLOM.length; }
    @Override public String getColumnName(int k) { return KOLOM[k]; }
    @Override public Class<?> getColumnClass(int k) { return TIPE[k]; }
    @Override public Object getValueAt(int b, int k) {
        RekapBuku x = data.get(b);
        return switch (k) {
            case 0 -> x.kode();
            case 1 -> x.judul();
            case 2 -> x.jumlah();
            default -> x.totalDenda();
        };
    }
}
