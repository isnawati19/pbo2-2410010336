package id.ac.uniska.pbo2.siperpus.view;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import id.ac.uniska.pbo2.siperpus.model.Anggota;

public class AnggotaTableModel extends AbstractTableModel {
    private static final String[] KOLOM = {"NPM", "Nama"};
    private static final Class<?>[] TIPE = {String.class, String.class};
    private List<Anggota> data = new ArrayList<>();
    private LocalDate acuan = LocalDate.now();
    public void setData(List<Anggota> baru, LocalDate tanggal) {
        data = new ArrayList<>(baru);
        acuan = tanggal;
        fireTableDataChanged();
    }
    public Anggota ambil(int baris) { return data.get(baris); }
    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return KOLOM.length; }
    @Override public String getColumnName(int k) { return KOLOM[k]; }
    @Override public Class<?> getColumnClass(int k) { return TIPE[k]; }
    @Override public Object getValueAt(int b, int k) {
        Anggota x = data.get(b);
        return switch (k) {
            case 0 -> x.npm();
            default -> x.nama();
        };
    }
}
