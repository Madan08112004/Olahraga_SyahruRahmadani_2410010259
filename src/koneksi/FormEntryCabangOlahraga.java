package koneksi;

import javax.swing.SwingUtilities;

public class FormEntryCabangOlahraga extends FormEntryDasar {

    public FormEntryCabangOlahraga() {
        super("ENTRY DATA CABANG OLAHRAGA", "cbo",
              new String[]{"kode_cbo", "nama_cbo"},
              new String[]{"Kode Cabang Olahraga", "Nama Cabang Olahraga"},
              -1, null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormEntryCabangOlahraga().setVisible(true));
    }
}