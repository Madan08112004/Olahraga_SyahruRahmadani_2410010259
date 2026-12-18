package koneksi;

import javax.swing.SwingUtilities;

public class FormEntryKejuaraan extends FormEntryDasar {

    public FormEntryKejuaraan() {
        super("ENTRY DATA KEJUARAAN", "kejuaraan",
              new String[]{"no_kejuaraan", "nama_kejuaraan"},
              new String[]{"Kode Kejuaraan", "Nama Kejuaraan"},
              -1, null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormEntryKejuaraan().setVisible(true));
    }
}