package koneksi;

import javax.swing.SwingUtilities;

public class FormEntryManajer extends FormEntryDasar {

    public FormEntryManajer() {
        super("ENTRY DATA MANAJER", "manajer",
              new String[]{"kode_manajer", "nama_manajer", "asal_manajer", "pengalaman"},
              new String[]{"Kode Manajer", "Nama Manajer", "Asal", "Pengalaman"},
              -1, null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormEntryManajer().setVisible(true));
    }
}