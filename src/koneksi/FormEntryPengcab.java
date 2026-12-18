package koneksi;

import javax.swing.SwingUtilities;

public class FormEntryPengcab extends FormEntryDasar {

    public FormEntryPengcab() {
        super("ENTRY DATA PENGCAB", "pengcab",
              new String[]{"kode_pengcab", "nama_pengcab", "kabupaten", "ketua"},
              new String[]{"Kode Pengcab", "Nama Pengcab", "Kabupaten/Kota", "Ketua"},
              -1, null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormEntryPengcab().setVisible(true));
    }
}