package id.ac.uniska.pbo2.siperpus.view;

import java.awt.Dimension;
import javax.swing.JFrame;

/** Jendela utama aplikasi; hanya membungkus PanelBuku. */
public class JendelaBuku extends JFrame {

    private final PanelBuku bukuPanel = new PanelBuku();

    public JendelaBuku(String judul) {
        super(judul);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(bukuPanel);
        setPreferredSize(new Dimension(900, 520));
        setMinimumSize(new Dimension(640, 360));
        pack();
        setLocationRelativeTo(null);
    }

    public PanelBuku getBukuPanel() {
        return bukuPanel;
    }
}
