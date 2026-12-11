package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import java.time.Year;
import java.util.regex.Pattern;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;

/**
 * Dialog isian buku untuk tambah dan ubah. Validasi format dilakukan di sini;
 * pemeriksaan kode ganda menjadi tugas controller.
 */
public class DialogBuku extends JDialog {

    private static final Pattern POLA_KODE = Pattern.compile("[A-Z]{2,5}-\\d{3}");

    private final int idAwal;
    private final JTextField kodeField = new JTextField(20);
    private final JTextField judulField = new JTextField(20);
    private final JTextField penulisField = new JTextField(20);
    private final JTextField tahunField = new JTextField(20);
    private final JTextField stokField = new JTextField(20);
    private Buku hasil;

    public DialogBuku(Window pemilik, String judul, Buku awal) {
        super(pemilik, judul, ModalityType.APPLICATION_MODAL);
        this.idAwal = awal == null ? 0 : awal.id();
        if (awal != null) {
            kodeField.setText(awal.kode());
            judulField.setText(awal.judul());
            penulisField.setText(awal.penulis());
            tahunField.setText(String.valueOf(awal.tahun()));
            stokField.setText(String.valueOf(awal.stok()));
        }

        JPanel isian = new JPanel(new GridBagLayout());
        isian.setBorder(BorderFactory.createEmptyBorder(12, 12, 4, 12));
        tambahBaris(isian, 0, "Kode (contoh: PBO-003)", kodeField);
        tambahBaris(isian, 1, "Judul", judulField);
        tambahBaris(isian, 2, "Penulis", penulisField);
        tambahBaris(isian, 3, "Tahun terbit", tahunField);
        tambahBaris(isian, 4, "Stok", stokField);

        JButton simpan = new JButton("Simpan");
        JButton batal = new JButton("Batal");
        simpan.addActionListener(e -> simpan());
        batal.addActionListener(e -> dispose());
        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 8));
        tombol.add(simpan);
        tombol.add(batal);

        getContentPane().add(isian, BorderLayout.CENTER);
        getContentPane().add(tombol, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(simpan);
        getRootPane().registerKeyboardAction(e -> dispose(),
                KeyStroke.getKeyStroke("ESCAPE"), JComponent.WHEN_IN_FOCUSED_WINDOW);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();
        setResizable(false);
        setLocationRelativeTo(pemilik);
    }

    /** Menampilkan dialog (modal). Mengembalikan Buku hasil isian, atau null jika dibatalkan. */
    public Buku tampilkan() {
        setVisible(true);
        return hasil;
    }

    private static void tambahBaris(JPanel panel, int baris, String label, JTextField field) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = baris;
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0;
        panel.add(new JLabel(label), c);
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        panel.add(field, c);
    }

    private void simpan() {
        String kode = kodeField.getText().trim().toUpperCase();
        String judul = judulField.getText().trim();
        String penulis = penulisField.getText().trim();

        if (!POLA_KODE.matcher(kode).matches()) {
            salah("Kode harus berformat huruf-strip-tiga angka, misalnya PBO-003.", kodeField);
            return;
        }
        if (judul.isEmpty()) {
            salah("Judul wajib diisi.", judulField);
            return;
        }
        if (penulis.isEmpty()) {
            salah("Penulis wajib diisi.", penulisField);
            return;
        }
        Integer tahun = bacaAngka(tahunField.getText());
        int tahunMaks = Year.now().getValue();
        if (tahun == null || tahun < 1900 || tahun > tahunMaks) {
            salah("Tahun terbit harus berupa angka antara 1900 dan " + tahunMaks + ".", tahunField);
            return;
        }
        Integer stok = bacaAngka(stokField.getText());
        if (stok == null || stok < 0 || stok > 9999) {
            salah("Stok harus berupa bilangan bulat 0 sampai 9999.", stokField);
            return;
        }
        hasil = new Buku(idAwal, kode, judul, penulis, tahun, stok);
        dispose();
    }

    private static Integer bacaAngka(String teks) {
        try {
            return Integer.valueOf(teks.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private void salah(String pesan, JTextField field) {
        JOptionPane.showMessageDialog(this, pesan, "Isian belum benar", JOptionPane.WARNING_MESSAGE);
        field.requestFocusInWindow();
    }
}
