package id.ac.uniska.pbo2.siperpus.view;

import java.time.LocalDate;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import id.ac.uniska.pbo2.siperpus.model.Buku;

public class PanelBuku extends javax.swing.JPanel {
    private final BukuTableModel model = new BukuTableModel();

    public PanelBuku() {
        initComponents();
        bukuTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bukuTable.getSelectionModel().addListSelectionListener(e -> {
            int i = bukuTable.getSelectedRow();
            if (i < 0) {
                return;
            }
            Buku x = model.ambil(i);
            kodeField.setText(String.valueOf(x.kode()));
            judulField.setText(String.valueOf(x.judul()));
            pengarangField.setText(String.valueOf(x.pengarang()));
            stokField.setText(String.valueOf(x.stok()));
        });
    }
    public JButton getTambahButton() { return tambahButton; }
    public JButton getUbahButton() { return ubahButton; }
    public JButton getHapusButton() { return hapusButton; }
    public String getKode() { return kodeField.getText().trim(); }
    public String getJudul() { return judulField.getText().trim(); }
    public String getPengarang() { return pengarangField.getText().trim(); }
    public String getStok() { return stokField.getText().trim(); }
    public int getIdTerpilih() {
        int i = bukuTable.getSelectedRow();
        return i < 0 ? 0 : model.ambil(i).id();
    }
    public void tampilkan(List<Buku> data) { model.setData(data, LocalDate.now()); }
    public void bersihkan() {
        kodeField.setText("");
        judulField.setText("");
        pengarangField.setText("");
        stokField.setText("");
    }
    public void info(String p) { JOptionPane.showMessageDialog(this, p); }
    public boolean konfirmasi(String p) {
        return JOptionPane.showConfirmDialog(this, p, "Konfirmasi", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gbc;
        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 8));
        formPanel = new javax.swing.JPanel();
        formPanel.setLayout(new java.awt.GridBagLayout());
        kodeLabel = new javax.swing.JLabel();
        kodeLabel.setText("Kode");
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = 0;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(kodeLabel, gbc);
        kodeField = new javax.swing.JTextField();
        kodeField.setColumns(30);
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = 2;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(kodeField, gbc);
        judulLabel = new javax.swing.JLabel();
        judulLabel.setText("Judul");
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = 0;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(judulLabel, gbc);
        judulField = new javax.swing.JTextField();
        judulField.setColumns(30);
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = 2;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(judulField, gbc);
        pengarangLabel = new javax.swing.JLabel();
        pengarangLabel.setText("Pengarang");
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.fill = 0;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(pengarangLabel, gbc);
        pengarangField = new javax.swing.JTextField();
        pengarangField.setColumns(30);
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.fill = 2;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(pengarangField, gbc);
        stokLabel = new javax.swing.JLabel();
        stokLabel.setText("Stok");
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.fill = 0;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(stokLabel, gbc);
        stokField = new javax.swing.JTextField();
        stokField.setColumns(30);
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.fill = 2;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(stokField, gbc);
        add(formPanel, java.awt.BorderLayout.NORTH);
        bukuTableScroll = new javax.swing.JScrollPane();
        bukuTable = new javax.swing.JTable();
        bukuTable.setModel(model);
        bukuTableScroll.setViewportView(bukuTable);
        add(bukuTableScroll, java.awt.BorderLayout.CENTER);
        tombolPanel = new javax.swing.JPanel();
        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        tambahButton = new javax.swing.JButton();
        tambahButton.setText("Tambah");
        tombolPanel.add(tambahButton);
        ubahButton = new javax.swing.JButton();
        ubahButton.setText("Simpan Perubahan");
        tombolPanel.add(ubahButton);
        hapusButton = new javax.swing.JButton();
        hapusButton.setText("Hapus");
        tombolPanel.add(hapusButton);
        add(tombolPanel, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel formPanel;
    private javax.swing.JLabel kodeLabel;
    private javax.swing.JTextField kodeField;
    private javax.swing.JLabel judulLabel;
    private javax.swing.JTextField judulField;
    private javax.swing.JLabel pengarangLabel;
    private javax.swing.JTextField pengarangField;
    private javax.swing.JLabel stokLabel;
    private javax.swing.JTextField stokField;
    private javax.swing.JScrollPane bukuTableScroll;
    private javax.swing.JTable bukuTable;
    private javax.swing.JPanel tombolPanel;
    private javax.swing.JButton tambahButton;
    private javax.swing.JButton ubahButton;
    private javax.swing.JButton hapusButton;
    // End of variables declaration//GEN-END:variables
}
