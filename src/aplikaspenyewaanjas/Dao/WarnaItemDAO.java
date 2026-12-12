package aplikaspenyewaanjas.Dao;

import aplikaspenyewaanjas.Model.WarnaItem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class WarnaItemDAO {

    public void tambahWarna(String namaWarna) throws SQLException {
        String sql = "INSERT INTO tb_warna_jas (warna_jas) VALUES (?)";
        try (Connection conn = DatabaseKoneksi.getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, namaWarna);
            ps.executeUpdate();
        }
    }

    public List<WarnaItem> getAllWarna() throws SQLException {
        List<WarnaItem> list = new ArrayList<>();
        String sql = "SELECT id_warna, warna_jas FROM tb_warna_jas ORDER BY id_warna";
        try (Connection conn = DatabaseKoneksi.getKoneksi();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new WarnaItem(rs.getInt("id_warna"), rs.getString("warna_jas")));
            }
        }
        return list;
    }

    public void updateWarna(int id, String namaWarna) throws SQLException {
        String sql = "UPDATE tb_warna_jas SET warna_jas = ? WHERE id_warna = ?";
        try (Connection conn = DatabaseKoneksi.getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, namaWarna);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void deleteWarna(int id) throws SQLException {
        String sql = "DELETE FROM tb_warna_jas WHERE id_warna = ?";
        try (Connection conn = DatabaseKoneksi.getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}