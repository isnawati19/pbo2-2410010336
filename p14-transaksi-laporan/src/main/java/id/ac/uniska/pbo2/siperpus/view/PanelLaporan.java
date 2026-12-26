package id.ac.uniska.pbo2.siperpus.view;

import java.awt.print.PrinterException;
import java.io.File;
import java.nio.file.Path;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.TableModel;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;

public class PanelLaporan extends javax.swing.JPanel {
    private final BarisLaporanTableModel peminjamanModel = new BarisLaporanTableModel();
    private final RekapBukuTableModel rekapModel = new RekapBukuTableModel();

    public PanelLaporan() {
        initComponents();
        dariField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        sampaiField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(200);
        rekapTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        rekapTable.getColumnModel().getColumn(1).setPreferredWidth(280);
    }
    public JButton getTampilkanButton() { return tampilkanButton; }
    public JButton getEksporButton() { return eksporButton; }
    public JButton getCetakButton() { return cetakButton; }
    public String getDari() { return dariField.getText(); }
    public String getSampai() { return sampaiField.getText(); }
    public void setRentang(String dari, String sampai) {
        dariField.setText(dari);
        sampaiField.setText(sampai);
    }
    public StatusPeminjaman getStatus() { return (StatusPeminjaman) statusCombo.getSelectedItem(); }
    public void tampilkanLaporan(List<BarisLaporan> daftar, List<RekapBuku> rekap, LocalDate acuan) {
        peminjamanModel.setData(daftar, acuan);
        rekapModel.setData(rekap, acuan);
    }
    public void tampilkanRingkasan(String teks) { ringkasanLabel.setText(teks); }
    private JTable tabelAktif() { return jenisLaporanTab.getSelectedIndex() == 0 ? peminjamanTable : rekapTable; }
    public TableModel getModelAktif() { return tabelAktif().getModel(); }
    public String getJudulLaporanAktif() { return jenisLaporanTab.getTitleAt(jenisLaporanTab.getSelectedIndex()); }
    public boolean cetakTabelAktif(String judul) throws PrinterException {
        return tabelAktif().print(JTable.PrintMode.FIT_WIDTH, new MessageFormat(judul),
                new MessageFormat("Halaman {0}"));
    }
    public Path pilihFileCsv(String namaAwal) {
        JFileChooser pemilih = new JFileChooser();
        pemilih.setSelectedFile(new File(namaAwal));
        if (pemilih.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        File file = pemilih.getSelectedFile();
        if (file.exists() && JOptionPane.showConfirmDialog(this, "Timpa file " + file.getName() + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return null;
        }
        return file.toPath();
    }
    public void tampilkanInfo(String p) { JOptionPane.showMessageDialog(this, p, "Informasi", JOptionPane.INFORMATION_MESSAGE); }
    public void tampilkanPeringatan(String p) { JOptionPane.showMessageDialog(this, p, "Peringatan", JOptionPane.WARNING_MESSAGE); }
    public void tampilkanKesalahan(String p) { JOptionPane.showMessageDialog(this, p, "Kesalahan", JOptionPane.ERROR_MESSAGE); }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 8));
        penyaringPanel = new javax.swing.JPanel();
        penyaringPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        dariLabel = new javax.swing.JLabel();
        dariLabel.setText("Tanggal pinjam dari");
        penyaringPanel.add(dariLabel);
        dariField = new javax.swing.JTextField();
        dariField.setColumns(10);
        penyaringPanel.add(dariField);
        sampaiLabel = new javax.swing.JLabel();
        sampaiLabel.setText("sampai");
        penyaringPanel.add(sampaiLabel);
        sampaiField = new javax.swing.JTextField();
        sampaiField.setColumns(10);
        penyaringPanel.add(sampaiField);
        statusLabel = new javax.swing.JLabel();
        statusLabel.setText("Status");
        penyaringPanel.add(statusLabel);
        statusCombo = new javax.swing.JComboBox<>();
        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman.values()));
        penyaringPanel.add(statusCombo);
        tampilkanButton = new javax.swing.JButton();
        tampilkanButton.setText("Tampilkan");
        penyaringPanel.add(tampilkanButton);
        add(penyaringPanel, java.awt.BorderLayout.NORTH);
        jenisLaporanTab = new javax.swing.JTabbedPane();
        peminjamanTableScroll = new javax.swing.JScrollPane();
        peminjamanTable = new javax.swing.JTable();
        peminjamanTable.setModel(peminjamanModel);
        peminjamanTableScroll.setViewportView(peminjamanTable);
        jenisLaporanTab.addTab("Daftar Peminjaman", peminjamanTableScroll);
        rekapTableScroll = new javax.swing.JScrollPane();
        rekapTable = new javax.swing.JTable();
        rekapTable.setModel(rekapModel);
        rekapTableScroll.setViewportView(rekapTable);
        jenisLaporanTab.addTab("Rekap per Buku", rekapTableScroll);
        add(jenisLaporanTab, java.awt.BorderLayout.CENTER);
        bawahPanel = new javax.swing.JPanel();
        bawahPanel.setLayout(new java.awt.BorderLayout(0, 0));
        ringkasanLabel = new javax.swing.JLabel();
        ringkasanLabel.setText(" ");
        bawahPanel.add(ringkasanLabel, java.awt.BorderLayout.CENTER);
        tombolPanel = new javax.swing.JPanel();
        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        eksporButton = new javax.swing.JButton();
        eksporButton.setText("Ekspor CSV");
        tombolPanel.add(eksporButton);
        cetakButton = new javax.swing.JButton();
        cetakButton.setText("Cetak");
        tombolPanel.add(cetakButton);
        bawahPanel.add(tombolPanel, java.awt.BorderLayout.EAST);
        add(bawahPanel, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel penyaringPanel;
    private javax.swing.JLabel dariLabel;
    private javax.swing.JTextField dariField;
    private javax.swing.JLabel sampaiLabel;
    private javax.swing.JTextField sampaiField;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JComboBox<StatusPeminjaman> statusCombo;
    private javax.swing.JButton tampilkanButton;
    private javax.swing.JTabbedPane jenisLaporanTab;
    private javax.swing.JScrollPane peminjamanTableScroll;
    private javax.swing.JTable peminjamanTable;
    private javax.swing.JScrollPane rekapTableScroll;
    private javax.swing.JTable rekapTable;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JLabel ringkasanLabel;
    private javax.swing.JPanel tombolPanel;
    private javax.swing.JButton eksporButton;
    private javax.swing.JButton cetakButton;
    // End of variables declaration//GEN-END:variables
}
