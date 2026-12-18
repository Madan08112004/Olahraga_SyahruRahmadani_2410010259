package koneksi;

import javax.swing.SwingUtilities;

public class FormEntryAtlit extends FormEntryDasar {

    public FormEntryAtlit() {
        super("ENTRY DATA ATLIT", "atlit",
              new String[]{"kode_atlit", "nama_atlit", "asal", "prestasi", "kode_pengcab"},
              new String[]{"Kode Atlit", "Nama Atlit", "Asal", "Prestasi", "Kode Pengcab"},
              4, new String[]{"pengcab", "kode_pengcab", "nama_pengcab", "Nama Pengcab"});
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormEntryAtlit().setVisible(true));
    }
}