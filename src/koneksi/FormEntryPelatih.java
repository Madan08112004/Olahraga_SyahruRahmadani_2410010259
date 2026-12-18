package koneksi;

import javax.swing.SwingUtilities;

public class FormEntryPelatih extends FormEntryDasar {

    public FormEntryPelatih() {
        super("ENTRY DATA PELATIH", "pelatih",
              new String[]{"kode_pelatih", "nama_pelatih", "alamat", "kegiatan", "kode_pengcab"},
              new String[]{"Kode Pelatih", "Nama Pelatih", "Alamat", "Kegiatan", "Kode Pengcab"},
              4, new String[]{"pengcab", "kode_pengcab", "nama_pengcab", "Nama Pengcab"});
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormEntryPelatih().setVisible(true));
    }
}