package aplikaspenyewaanjas.Dao;

import aplikaspenyewaanjas.Model.KategoriItem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class KategoriItemDao {

    public void tambahKategori(String namaKategori) throws SQLException {
        String sql = "INSERT INTO tb_kategori_jas (kategori) VALUES (?)";
        try (Connection conn = DatabaseKoneksi.getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, namaKategori);
            ps.executeUpdate();
        }
    }

    public List<KategoriItem> getAllKategori() throws SQLException {
        List<KategoriItem> list = new ArrayList<>();
        String sql = "SELECT id_kategori, kategori FROM tb_kategori_jas ORDER BY id_kategori";
        try (Connection conn = DatabaseKoneksi.getKoneksi();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new KategoriItem(rs.getInt("id_kategori"), rs.getString("kategori")));
            }
        }
        return list;
    }

    public void updateKategori(int id, String namaKategori) throws SQLException {
        String sql = "UPDATE tb_kategori_jas SET kategori = ? WHERE id_kategori = ?";
        try (Connection conn = DatabaseKoneksi.getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, namaKategori);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void deleteKategori(int id) throws SQLException {
        String sql = "DELETE FROM tb_kategori_jas WHERE id_kategori = ?";
        try (Connection conn = DatabaseKoneksi.getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}