package aplikaspenyewaanjas;

import aplikaspenyewaanjas.Dao.WarnaItemDAO;
import aplikaspenyewaanjas.Model.WarnaItem;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class WarnaForm extends JFrame {

    private final WarnaItemDAO dao = new WarnaItemDAO();
    private final JTextField txtWarna = new JTextField(20);
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Warna"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    private final JTable tabel = new JTable(model);
    private int idDipilih = -1;

    public WarnaForm() {
        setTitle("Kelola Warna Jas");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(480, 380);
        setLocationRelativeTo(null);

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        atas.add(new JLabel("Nama warna:"));
        atas.add(txtWarna);

        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");

        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bawah.add(btnTambah);
        bawah.add(btnUbah);
        bawah.add(btnHapus);
        bawah.add(btnReset);

        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.getSelectionModel().addListSelectionListener(ev -> {
            int baris = tabel.getSelectedRow();
            if (!ev.getValueIsAdjusting() && baris >= 0) {
                idDipilih = (int) model.getValueAt(baris, 0);
                txtWarna.setText(model.getValueAt(baris, 1).toString());
            }
        });

        btnTambah.addActionListener(ev -> tambah());
        btnUbah.addActionListener(ev -> ubah());
        btnHapus.addActionListener(ev -> hapus());
        btnReset.addActionListener(ev -> reset());

        muatData();
    }

    private void muatData() {
        model.setRowCount(0);
        try {
            List<WarnaItem> daftar = dao.getAllWarna();
            for (WarnaItem w : daftar) {
                model.addRow(new Object[]{w.getId(), w.getWarna()});
            }
        } catch (SQLException ex) {
            pesan("Gagal memuat data: " + ex.getMessage());
        }
    }

    private boolean sudahAda(String nama, int kecualiId) throws SQLException {
        for (WarnaItem w : dao.getAllWarna()) {
            if (w.getId() != kecualiId && w.getWarna().equalsIgnoreCase(nama)) {
                return true;
            }
        }
        return false;
    }

    private void tambah() {
        String nama = txtWarna.getText().trim();
        if (nama.isEmpty()) {
            pesan("Nama warna tidak boleh kosong");
            return;
        }
        try {
            if (sudahAda(nama, -1)) {
                pesan("Warna \"" + nama + "\" sudah ada");
                return;
            }
            dao.tambahWarna(nama);
            reset();
            muatData();
            pesan("Warna berhasil ditambahkan");
        } catch (SQLException ex) {
            pesan("Gagal menambah warna: " + ex.getMessage());
        }
    }

    private void ubah() {
        if (idDipilih < 0) {
            pesan("Pilih dulu warna di tabel yang mau diubah");
            return;
        }
        String nama = txtWarna.getText().trim();
        if (nama.isEmpty()) {
            pesan("Nama warna tidak boleh kosong");
            return;
        }
        try {
            if (sudahAda(nama, idDipilih)) {
                pesan("Warna \"" + nama + "\" sudah ada");
                return;
            }
            dao.updateWarna(idDipilih, nama);
            reset();
            muatData();
            pesan("Warna berhasil diubah");
        } catch (SQLException ex) {
            pesan("Gagal mengubah warna: " + ex.getMessage());
        }
    }

    private void hapus() {
        if (idDipilih < 0) {
            pesan("Pilih dulu warna di tabel yang mau dihapus");
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this,
                "Yakin menghapus warna ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            dao.deleteWarna(idDipilih);
            reset();
            muatData();
            pesan("Warna berhasil dihapus");
        } catch (SQLException ex) {
            if (ex.getErrorCode() == 1451) {
                pesan("Warna tidak bisa dihapus karena masih dipakai oleh data jas");
            } else {
                pesan("Gagal menghapus warna: " + ex.getMessage());
            }
        }
    }

    private void reset() {
        txtWarna.setText("");
        idDipilih = -1;
        tabel.clearSelection();
    }

    private void pesan(String teks) {
        JOptionPane.showMessageDialog(this, teks);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WarnaForm().setVisible(true));
    }
}