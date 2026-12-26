package id.ac.uniska.pbo2.siperpus.view;

import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.Buku;

public class PenampilPilihan extends DefaultListCellRenderer {
    @Override public Component getListCellRendererComponent(JList<?> list, Object nilai, int i,
            boolean dipilih, boolean fokus) {
        super.getListCellRendererComponent(list, nilai, i, dipilih, fokus);
        if (nilai instanceof Anggota a) {
            setText(a.npm() + "  " + a.nama());
        } else if (nilai instanceof Buku b) {
            setText(b.kode() + "  " + b.judul() + " (stok " + b.stok() + ")");
        }
        return this;
    }
}
