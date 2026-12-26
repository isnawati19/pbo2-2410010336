package id.ac.uniska.pbo2.siperpus.view;

import java.time.LocalDate;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.Buku;

public class PanelPeminjaman extends javax.swing.JPanel {
    private final BarisLaporanTableModel model = new BarisLaporanTableModel();

    public PanelPeminjaman() {
        initComponents();
        peminjamanBaruLabel.putClientProperty("FlatLaf.styleClass", "h4");
        belumKembaliLabel.putClientProperty("FlatLaf.styleClass", "h4");
        anggotaCombo.setRenderer(new PenampilPilihan());
        bukuCombo.setRenderer(new PenampilPilihan());
        tanggalPinjamField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        tanggalKembaliField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        peminjamanTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(220);
        peminjamanTable.getSelectionModel().addListSelectionListener(
                e -> kembalikanButton.setEnabled(peminjamanTable.getSelectedRow() >= 0));
    }
    public JButton getPinjamButton() { return pinjamButton; }
    public JButton getKembalikanButton() { return kembalikanButton; }
    public Anggota getAnggotaTerpilih() { return (Anggota) anggotaCombo.getSelectedItem(); }
    public Buku getBukuTerpilih() { return (Buku) bukuCombo.getSelectedItem(); }
    public String getTanggalPinjam() { return tanggalPinjamField.getText(); }
    public String getTanggalKembali() { return tanggalKembaliField.getText(); }
    public void setTanggal(String t) {
        tanggalPinjamField.setText(t);
        tanggalKembaliField.setText(t);
    }
    public BarisLaporan getPeminjamanTerpilih() {
        int i = peminjamanTable.getSelectedRow();
        return i < 0 ? null : model.ambil(peminjamanTable.convertRowIndexToModel(i));
    }
    public void tampilkanPilihan(List<Anggota> anggota, List<Buku> buku) {
        anggotaCombo.removeAllItems();
        anggota.forEach(anggotaCombo::addItem);
        bukuCombo.removeAllItems();
        buku.forEach(bukuCombo::addItem);
    }
    public void tampilkanPeminjamanAktif(List<BarisLaporan> data, LocalDate acuan) {
        model.setData(data, acuan);
        statusLabel.setText(data.size() + " buku belum dikembalikan");
    }
    public boolean konfirmasi(String p) {
        return JOptionPane.showConfirmDialog(this, p, "Konfirmasi", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
    public void tampilkanInfo(String p) { JOptionPane.showMessageDialog(this, p, "Informasi", JOptionPane.INFORMATION_MESSAGE); }
    public void tampilkanPeringatan(String p) { JOptionPane.showMessageDialog(this, p, "Peringatan", JOptionPane.WARNING_MESSAGE); }
    public void tampilkanKesalahan(String p) { JOptionPane.showMessageDialog(this, p, "Kesalahan", JOptionPane.ERROR_MESSAGE); }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gbc;
        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 16));
        atasPanel = new javax.swing.JPanel();
        atasPanel.setLayout(new java.awt.BorderLayout(0, 6));
        peminjamanBaruLabel = new javax.swing.JLabel();
        peminjamanBaruLabel.setText("Peminjaman baru");
        atasPanel.add(peminjamanBaruLabel, java.awt.BorderLayout.NORTH);
        formPanel = new javax.swing.JPanel();
        formPanel.setLayout(new java.awt.GridBagLayout());
        anggotaLabel = new javax.swing.JLabel();
        anggotaLabel.setText("Anggota");
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = 0;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(anggotaLabel, gbc);
        anggotaCombo = new javax.swing.JComboBox<>();
        anggotaCombo.setModel(new javax.swing.DefaultComboBoxModel<>());
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = 2;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(anggotaCombo, gbc);
        tanggalPinjamLabel = new javax.swing.JLabel();
        tanggalPinjamLabel.setText("Tanggal pinjam");
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.fill = 0;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(tanggalPinjamLabel, gbc);
        tanggalPinjamField = new javax.swing.JTextField();
        tanggalPinjamField.setColumns(10);
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 3;
        gbc.gridy = 0;
        gbc.fill = 0;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(tanggalPinjamField, gbc);
        bukuLabel = new javax.swing.JLabel();
        bukuLabel.setText("Buku");
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = 0;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(bukuLabel, gbc);
        bukuCombo = new javax.swing.JComboBox<>();
        bukuCombo.setModel(new javax.swing.DefaultComboBoxModel<>());
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = 2;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(bukuCombo, gbc);
        pinjamButton = new javax.swing.JButton();
        pinjamButton.setText("Pinjam");
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 3;
        gbc.gridy = 1;
        gbc.fill = 2;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(pinjamButton, gbc);
        atasPanel.add(formPanel, java.awt.BorderLayout.CENTER);
        add(atasPanel, java.awt.BorderLayout.NORTH);
        tengahPanel = new javax.swing.JPanel();
        tengahPanel.setLayout(new java.awt.BorderLayout(0, 6));
        belumKembaliLabel = new javax.swing.JLabel();
        belumKembaliLabel.setText("Buku yang belum dikembalikan");
        tengahPanel.add(belumKembaliLabel, java.awt.BorderLayout.NORTH);
        peminjamanTableScroll = new javax.swing.JScrollPane();
        peminjamanTable = new javax.swing.JTable();
        peminjamanTable.setModel(model);
        peminjamanTableScroll.setViewportView(peminjamanTable);
        tengahPanel.add(peminjamanTableScroll, java.awt.BorderLayout.CENTER);
        bawahPanel = new javax.swing.JPanel();
        bawahPanel.setLayout(new java.awt.BorderLayout(0, 8));
        kembaliPanel = new javax.swing.JPanel();
        kembaliPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        tanggalKembaliLabel = new javax.swing.JLabel();
        tanggalKembaliLabel.setText("Tanggal kembali");
        kembaliPanel.add(tanggalKembaliLabel);
        tanggalKembaliField = new javax.swing.JTextField();
        tanggalKembaliField.setColumns(10);
        kembaliPanel.add(tanggalKembaliField);
        kembalikanButton = new javax.swing.JButton();
        kembalikanButton.setText("Kembalikan");
        kembalikanButton.setEnabled(false);
        kembaliPanel.add(kembalikanButton);
        bawahPanel.add(kembaliPanel, java.awt.BorderLayout.CENTER);
        statusLabel = new javax.swing.JLabel();
        statusLabel.setText(" ");
        bawahPanel.add(statusLabel, java.awt.BorderLayout.SOUTH);
        tengahPanel.add(bawahPanel, java.awt.BorderLayout.SOUTH);
        add(tengahPanel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel atasPanel;
    private javax.swing.JLabel peminjamanBaruLabel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JLabel anggotaLabel;
    private javax.swing.JComboBox<Anggota> anggotaCombo;
    private javax.swing.JLabel tanggalPinjamLabel;
    private javax.swing.JTextField tanggalPinjamField;
    private javax.swing.JLabel bukuLabel;
    private javax.swing.JComboBox<Buku> bukuCombo;
    private javax.swing.JButton pinjamButton;
    private javax.swing.JPanel tengahPanel;
    private javax.swing.JLabel belumKembaliLabel;
    private javax.swing.JScrollPane peminjamanTableScroll;
    private javax.swing.JTable peminjamanTable;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JPanel kembaliPanel;
    private javax.swing.JLabel tanggalKembaliLabel;
    private javax.swing.JTextField tanggalKembaliField;
    private javax.swing.JButton kembalikanButton;
    private javax.swing.JLabel statusLabel;
    // End of variables declaration//GEN-END:variables
}
