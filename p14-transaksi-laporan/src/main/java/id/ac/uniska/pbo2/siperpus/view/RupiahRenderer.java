package id.ac.uniska.pbo2.siperpus.view;

import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import id.ac.uniska.pbo2.siperpus.util.Format;

public class RupiahRenderer extends DefaultTableCellRenderer {
    public RupiahRenderer() { setHorizontalAlignment(SwingConstants.RIGHT); }
    @Override protected void setValue(Object nilai) {
        setText(nilai instanceof Long n ? Format.rupiah(n) : "");
    }
}
