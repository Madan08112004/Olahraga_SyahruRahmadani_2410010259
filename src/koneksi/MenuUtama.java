package koneksi;

import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class MenuUtama extends JFrame {

    public MenuUtama() {
        super("Sistem Informasi Kejuaraan Olahraga Pelajar");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(0, 1, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));

        tambah(panel, "Entry Data Atlit", () -> new FormEntryAtlit().setVisible(true));
        tambah(panel, "Entry Data Pelatih", () -> new FormEntryPelatih().setVisible(true));
        tambah(panel, "Entry Data Manajer", () -> new FormEntryManajer().setVisible(true));
        tambah(panel, "Entry Data Pengcab", () -> new FormEntryPengcab().setVisible(true));
        tambah(panel, "Entry Data Cabang Olahraga", () -> new FormEntryCabangOlahraga().setVisible(true));
        tambah(panel, "Entry Data Kejuaraan", () -> new FormEntryKejuaraan().setVisible(true));
        tambah(panel, "Keluar", () -> System.exit(0));

        add(panel);
        pack();
        setLocationRelativeTo(null);
    }

    private void tambah(JPanel panel, String teks, Runnable aksi) {
        JButton b = new JButton(teks);
        b.addActionListener(e -> aksi.run());
        panel.add(b);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuUtama().setVisible(true));
    }
}