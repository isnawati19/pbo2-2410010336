package id.ac.uniska.pbo2.siperpus.view;

import java.time.LocalDate;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import id.ac.uniska.pbo2.siperpus.model.Anggota;

public class PanelAnggota extends javax.swing.JPanel {
    private final AnggotaTableModel model = new AnggotaTableModel();

    public PanelAnggota() {
        initComponents();
        anggotaTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        anggotaTable.getSelectionModel().addListSelectionListener(e -> {
            int i = anggotaTable.getSelectedRow();
            if (i < 0) {
                return;
            }
            Anggota x = model.ambil(i);
            npmField.setText(String.valueOf(x.npm()));
            namaField.setText(String.valueOf(x.nama()));
        });
    }
    public JButton getTambahButton() { return tambahButton; }
    public JButton getUbahButton() { return ubahButton; }
    public JButton getHapusButton() { return hapusButton; }
    public String getNpm() { return npmField.getText().trim(); }
    public String getNama() { return namaField.getText().trim(); }
    public int getIdTerpilih() {
        int i = anggotaTable.getSelectedRow();
        return i < 0 ? 0 : model.ambil(i).id();
    }
    public void tampilkan(List<Anggota> data) { model.setData(data, LocalDate.now()); }
    public void bersihkan() {
        npmField.setText("");
        namaField.setText("");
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
        npmLabel = new javax.swing.JLabel();
        npmLabel.setText("NPM");
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = 0;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(npmLabel, gbc);
        npmField = new javax.swing.JTextField();
        npmField.setColumns(30);
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = 2;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(npmField, gbc);
        namaLabel = new javax.swing.JLabel();
        namaLabel.setText("Nama");
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = 0;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(namaLabel, gbc);
        namaField = new javax.swing.JTextField();
        namaField.setColumns(30);
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = 2;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(namaField, gbc);
        add(formPanel, java.awt.BorderLayout.NORTH);
        anggotaTableScroll = new javax.swing.JScrollPane();
        anggotaTable = new javax.swing.JTable();
        anggotaTable.setModel(model);
        anggotaTableScroll.setViewportView(anggotaTable);
        add(anggotaTableScroll, java.awt.BorderLayout.CENTER);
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
    private javax.swing.JLabel npmLabel;
    private javax.swing.JTextField npmField;
    private javax.swing.JLabel namaLabel;
    private javax.swing.JTextField namaField;
    private javax.swing.JScrollPane anggotaTableScroll;
    private javax.swing.JTable anggotaTable;
    private javax.swing.JPanel tombolPanel;
    private javax.swing.JButton tambahButton;
    private javax.swing.JButton ubahButton;
    private javax.swing.JButton hapusButton;
    // End of variables declaration//GEN-END:variables
}
