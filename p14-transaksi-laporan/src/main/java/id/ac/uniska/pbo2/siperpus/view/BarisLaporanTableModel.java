package id.ac.uniska.pbo2.siperpus.view;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import id.ac.uniska.pbo2.siperpus.util.Format;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;

public class BarisLaporanTableModel extends AbstractTableModel {
    private static final String[] KOLOM = {"No", "NPM", "Nama", "Kode", "Judul", "Tgl Pinjam", "Jatuh Tempo", "Tgl Kembali", "Denda", "Status"};
    private static final Class<?>[] TIPE = {Integer.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, Long.class, String.class};
    private List<BarisLaporan> data = new ArrayList<>();
    private LocalDate acuan = LocalDate.now();
    public void setData(List<BarisLaporan> baru, LocalDate tanggal) {
        data = new ArrayList<>(baru);
        acuan = tanggal;
        fireTableDataChanged();
    }
    public BarisLaporan ambil(int baris) { return data.get(baris); }
    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return KOLOM.length; }
    @Override public String getColumnName(int k) { return KOLOM[k]; }
    @Override public Class<?> getColumnClass(int k) { return TIPE[k]; }
    @Override public Object getValueAt(int b, int k) {
        BarisLaporan x = data.get(b);
        return switch (k) {
            case 0 -> x.idPeminjaman();
            case 1 -> x.npm();
            case 2 -> x.namaAnggota();
            case 3 -> x.kodeBuku();
            case 4 -> x.judulBuku();
            case 5 -> Format.tanggal(x.tanggalPinjam());
            case 6 -> Format.tanggal(x.jatuhTempo());
            case 7 -> Format.tanggal(x.tanggalKembali());
            case 8 -> x.denda();
            default -> x.status(acuan);
        };
    }
}
