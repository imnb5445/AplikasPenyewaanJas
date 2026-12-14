package aplikaspenyewaanjas;

import aplikaspenyewaanjas.Dao.KategoriItemDao;
import aplikaspenyewaanjas.Model.KategoriItem;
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

public class KategoriForm extends JFrame {

    private static final int BATAS_KARAKTER = 20; // sesuai varchar(20) di tb_kategori_jas

    private final KategoriItemDao dao = new KategoriItemDao();
    private final JTextField txtKategori = new JTextField(20);
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Kategori"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    private final JTable tabel = new JTable(model);
    private int idDipilih = -1;

    public KategoriForm() {
        setTitle("Kelola Kategori Jas");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(480, 380);
        setLocationRelativeTo(null);

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        atas.add(new JLabel("Nama kategori:"));
        atas.add(txtKategori);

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
                txtKategori.setText(model.getValueAt(baris, 1).toString());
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
            List<KategoriItem> daftar = dao.getAllKategori();
            for (KategoriItem k : daftar) {
                model.addRow(new Object[]{k.getId(), k.getKatagori()});
            }
        } catch (SQLException ex) {
            pesan("Gagal memuat data: " + ex.getMessage());
        }
    }

    private boolean sudahAda(String nama, int kecualiId) throws SQLException {
        for (KategoriItem k : dao.getAllKategori()) {
            if (k.getId() != kecualiId && k.getKatagori().equalsIgnoreCase(nama)) {
                return true;
            }
        }
        return false;
    }

    private boolean valid(String nama) {
        if (nama.isEmpty()) {
            pesan("Nama kategori tidak boleh kosong");
            return false;
        }
        if (nama.length() > BATAS_KARAKTER) {
            pesan("Nama kategori maksimal " + BATAS_KARAKTER + " karakter");
            return false;
        }
        return true;
    }

    private void tambah() {
        String nama = txtKategori.getText().trim();
        if (!valid(nama)) {
            return;
        }
        try {
            if (sudahAda(nama, -1)) {
                pesan("Kategori \"" + nama + "\" sudah ada");
                return;
            }
            dao.tambahKategori(nama);
            reset();
            muatData();
            pesan("Kategori berhasil ditambahkan");
        } catch (SQLException ex) {
            pesan("Gagal menambah kategori: " + ex.getMessage());
        }
    }

    private void ubah() {
        if (idDipilih < 0) {
            pesan("Pilih dulu kategori di tabel yang mau diubah");
            return;
        }
        String nama = txtKategori.getText().trim();
        if (!valid(nama)) {
            return;
        }
        try {
            if (sudahAda(nama, idDipilih)) {
                pesan("Kategori \"" + nama + "\" sudah ada");
                return;
            }
            dao.updateKategori(idDipilih, nama);
            reset();
            muatData();
            pesan("Kategori berhasil diubah");
        } catch (SQLException ex) {
            pesan("Gagal mengubah kategori: " + ex.getMessage());
        }
    }

    private void hapus() {
        if (idDipilih < 0) {
            pesan("Pilih dulu kategori di tabel yang mau dihapus");
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this,
                "Yakin menghapus kategori ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            dao.deleteKategori(idDipilih);
            reset();
            muatData();
            pesan("Kategori berhasil dihapus");
        } catch (SQLException ex) {
            if (ex.getErrorCode() == 1451) {
                pesan("Kategori tidak bisa dihapus karena masih dipakai oleh data jas");
            } else {
                pesan("Gagal menghapus kategori: " + ex.getMessage());
            }
        }
    }

    private void reset() {
        txtKategori.setText("");
        idDipilih = -1;
        tabel.clearSelection();
    }

    private void pesan(String teks) {
        JOptionPane.showMessageDialog(this, teks);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KategoriForm().setVisible(true));
    }
}