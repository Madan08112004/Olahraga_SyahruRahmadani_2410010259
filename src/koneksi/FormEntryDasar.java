package koneksi;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class FormEntryDasar extends JFrame {

    private final String tabel;
    private final String[] kolom;
    private final String[] label;
    private final int idxLookup;
    private final String[] lookup;

    private final JTextField[] txt;
    private final JTextField txtNamaLookup = new JTextField(15);

    private final JButton btnCari   = new JButton("Cari");
    private final JButton btnSimpan = new JButton("Simpan");
    private final JButton btnUbah   = new JButton("Ubah");
    private final JButton btnHapus  = new JButton("Hapus");
    private final JButton btnBatal  = new JButton("Batal");
    private final JButton btnKeluar = new JButton("Keluar");

    private final DefaultTableModel model;
    private final JTable tabelData;

    public FormEntryDasar(String judul, String tabel, String[] kolom, String[] label,
                          int idxLookup, String[] lookup) {
        super("FORM " + judul);
        this.tabel = tabel;
        this.kolom = kolom;
        this.label = label;
        this.idxLookup = idxLookup;
        this.lookup = lookup;

        txt = new JTextField[kolom.length];
        for (int i = 0; i < txt.length; i++) {
            txt[i] = new JTextField(15);
        }
        model = new DefaultTableModel(label, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelData = new JTable(model);

        buatTampilan(judul);
        pasangAksi();
        txtNamaLookup.setEditable(false);
        bersih();
        tampilData();
    }

    private void buatTampilan(String judul) {
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Data"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.anchor = GridBagConstraints.WEST;

        int baris = 0;
        for (int i = 0; i < kolom.length; i++) {
            g.gridx = 0;
            g.gridy = baris;
            panelForm.add(new JLabel(label[i]), g);
            g.gridx = 1;
            panelForm.add(txt[i], g);
            if (i == idxLookup) {
                g.gridx = 2;
                panelForm.add(btnCari, g);
                baris++;
                g.gridx = 0;
                g.gridy = baris;
                panelForm.add(new JLabel(lookup[3]), g);
                g.gridx = 1;
                panelForm.add(txtNamaLookup, g);
            }
            baris++;
        }

        JLabel lblJudul = new JLabel(judul, JLabel.CENTER);
        lblJudul.setFont(lblJudul.getFont().deriveFont(Font.BOLD, 16f));

        JPanel utara = new JPanel(new BorderLayout());
        utara.add(lblJudul, BorderLayout.NORTH);
        utara.add(panelForm, BorderLayout.CENTER);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        panelTombol.add(btnSimpan);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBatal);
        panelTombol.add(btnKeluar);

        JScrollPane scroll = new JScrollPane(tabelData);
        scroll.setPreferredSize(new Dimension(600, 160));

        add(utara, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelTombol, BorderLayout.SOUTH);

        setSize(660, 330 + 35 * baris);
        setLocationRelativeTo(null);
    }

    private void pasangAksi() {
        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnBatal.addActionListener(e -> bersih());
        btnKeluar.addActionListener(e -> dispose());
        btnCari.addActionListener(e -> cariLookup());
        tabelData.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                isiFormDariTabel();
            }
        });
    }

    private void tampilData() {
        model.setRowCount(0);
        String sql = "SELECT " + String.join(", ", kolom)
                + " FROM " + tabel + " ORDER BY " + kolom[0];
        try (Connection c = Koneksi.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Object[] baris = new Object[kolom.length];
                for (int i = 0; i < kolom.length; i++) {
                    baris[i] = rs.getString(i + 1);
                }
                model.addRow(baris);
            }
        } catch (SQLException ex) {
            pesanError("Gagal menampilkan data", ex);
        }
    }

    private void simpan() {
        if (!valid()) {
            return;
        }
        String[] tanya = new String[kolom.length];
        java.util.Arrays.fill(tanya, "?");
        String sql = "INSERT INTO " + tabel + " (" + String.join(", ", kolom)
                + ") VALUES (" + String.join(", ", tanya) + ")";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < kolom.length; i++) {
                ps.setString(i + 1, txt[i].getText().trim());
            }
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan");
            bersih();
            tampilData();
        } catch (SQLException ex) {
            pesanError("Gagal menyimpan data", ex);
        }
    }

    private void ubah() {
        if (!valid()) {
            return;
        }
        StringBuilder set = new StringBuilder();
        for (int i = 1; i < kolom.length; i++) {
            if (i > 1) {
                set.append(", ");
            }
            set.append(kolom[i]).append(" = ?");
        }
        String sql = "UPDATE " + tabel + " SET " + set + " WHERE " + kolom[0] + " = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 1; i < kolom.length; i++) {
                ps.setString(i, txt[i].getText().trim());
            }
            ps.setString(kolom.length, txt[0].getText().trim());
            int jumlah = ps.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(this, "Data berhasil diubah");
                bersih();
                tampilData();
            } else {
                JOptionPane.showMessageDialog(this, "Data tidak ditemukan");
            }
        } catch (SQLException ex) {
            pesanError("Gagal mengubah data", ex);
        }
    }

    private void hapus() {
        if (txt[0].getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu");
            return;
        }
        int pilih = JOptionPane.showConfirmDialog(this, "Yakin hapus data ini?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (pilih != JOptionPane.YES_OPTION) {
            return;
        }
        String sql = "DELETE FROM " + tabel + " WHERE " + kolom[0] + " = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, txt[0].getText().trim());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus");
            bersih();
            tampilData();
        } catch (SQLException ex) {
            pesanError("Gagal menghapus data", ex);
        }
    }

    private void cariLookup() {
        JComboBox<String> combo = new JComboBox<>();
        String sql = "SELECT " + lookup[1] + ", " + lookup[2]
                + " FROM " + lookup[0] + " ORDER BY " + lookup[1];
        try (Connection c = Koneksi.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                combo.addItem(rs.getString(1) + " - " + rs.getString(2));
            }
        } catch (SQLException ex) {
            pesanError("Gagal mengambil data referensi", ex);
            return;
        }
        if (combo.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, "Data " + lookup[0] + " masih kosong");
            return;
        }
        int pilih = JOptionPane.showConfirmDialog(this, combo, "Pilih data",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (pilih == JOptionPane.OK_OPTION && combo.getSelectedItem() != null) {
            String[] bagian = combo.getSelectedItem().toString().split(" - ", 2);
            txt[idxLookup].setText(bagian[0]);
            txtNamaLookup.setText(bagian.length > 1 ? bagian[1] : "");
        }
    }

    private String namaLookup(String kode) {
        String sql = "SELECT " + lookup[2] + " FROM " + lookup[0]
                + " WHERE " + lookup[1] + " = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, kode);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        } catch (SQLException ex) {
            pesanError("Gagal mengambil data referensi", ex);
        }
        return "";
    }

    private void isiFormDariTabel() {
        int baris = tabelData.getSelectedRow();
        if (baris < 0) {
            return;
        }
        for (int i = 0; i < kolom.length; i++) {
            Object nilai = model.getValueAt(baris, i);
            txt[i].setText(nilai == null ? "" : nilai.toString());
        }
        if (idxLookup >= 0) {
            txtNamaLookup.setText(namaLookup(txt[idxLookup].getText()));
        }
        txt[0].setEditable(false);
        btnSimpan.setEnabled(false);
    }

    private void bersih() {
        for (JTextField f : txt) {
            f.setText("");
        }
        txtNamaLookup.setText("");
        txt[0].setEditable(true);
        btnSimpan.setEnabled(true);
        tabelData.clearSelection();
        txt[0].requestFocus();
    }

    private boolean valid() {
        for (int i = 0; i < txt.length; i++) {
            if (txt[i].getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, label[i] + " wajib diisi");
                txt[i].requestFocus();
                return false;
            }
        }
        return true;
    }

    private void pesanError(String judul, SQLException ex) {
        String isi = ex.getMessage();
        if (ex.getErrorCode() == 1062) {
            isi = "Kode sudah ada";
        } else if (ex.getErrorCode() == 1452) {
            isi = "Data referensi tidak ditemukan. Gunakan tombol Cari.";
        } else if (ex.getErrorCode() == 1451) {
            isi = "Data masih dipakai di tabel lain, tidak bisa dihapus/diubah";
        }
        JOptionPane.showMessageDialog(this, isi, judul, JOptionPane.ERROR_MESSAGE);
    }
}