package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Window;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;

/** View daftar buku: tombol aksi, kolom pencarian, dan JTable. Tidak ada SQL di kelas ini. */
public class PanelBuku extends JPanel {

    private final JButton tambahButton = new JButton("Tambah");
    private final JButton ubahButton = new JButton("Ubah");
    private final JButton hapusButton = new JButton("Hapus");
    private final JButton cariButton = new JButton("Cari");
    private final JTextField cariField = new JTextField(22);
    private final BukuTableModel model = new BukuTableModel();
    private final JTable tabel = new JTable(model);
    private final JLabel statusLabel = new JLabel(" ");

    public PanelBuku() {
        super(new BorderLayout(0, 6));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        cariField.putClientProperty("JTextField.placeholderText", "Kode, judul, atau penulis");
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(24);
        tabel.setAutoCreateRowSorter(true);
        tabel.getTableHeader().setReorderingAllowed(false);

        JPanel kiri = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        kiri.add(tambahButton);
        kiri.add(ubahButton);
        kiri.add(hapusButton);
        JPanel kanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        kanan.add(cariField);
        kanan.add(cariButton);
        JPanel atas = new JPanel(new BorderLayout());
        atas.add(kiri, BorderLayout.WEST);
        atas.add(kanan, BorderLayout.EAST);

        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
    }

    // ---- akses komponen untuk controller ----

    public JButton getTambahButton() {
        return tambahButton;
    }

    public JButton getUbahButton() {
        return ubahButton;
    }

    public JButton getHapusButton() {
        return hapusButton;
    }

    public JButton getCariButton() {
        return cariButton;
    }

    public JTextField getCariField() {
        return cariField;
    }

    public String getKataKunci() {
        return cariField.getText().trim();
    }

    /** Buku pada baris yang sedang dipilih, atau null (dengan pesan) jika belum ada yang dipilih. */
    public Buku getBukuTerpilih() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            tampilkanInfo("Pilih satu buku pada tabel terlebih dahulu.");
            return null;
        }
        return model.getBuku(tabel.convertRowIndexToModel(baris));
    }

    // ---- tampilan ----

    public void tampilkanData(List<Buku> data) {
        model.setData(data);
        statusLabel.setText("Menampilkan " + data.size() + " buku");
    }

    /** Membuka dialog isian. Mengembalikan null jika pengguna membatalkan. */
    public Buku tampilkanDialog(String judul, Buku awal) {
        Window pemilik = SwingUtilities.getWindowAncestor(this);
        return new DialogBuku(pemilik, judul, awal).tampilkan();
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Kesalahan", JOptionPane.ERROR_MESSAGE);
    }

    public void tampilkanInfo(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    public boolean konfirmasi(String pertanyaan) {
        return JOptionPane.showConfirmDialog(this, pertanyaan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }
}
