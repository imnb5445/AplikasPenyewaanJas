/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Dao;
import aplikaspenyewaanjas.Dao.DatabaseKoneksi;
import aplikaspenyewaanjas.Model.Jas;
import aplikaspenyewaanjas.Model.KategoriItem;
import aplikaspenyewaanjas.Model.WarnaItem;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Statement; 
import java.sql.PreparedStatement;  
import java.sql.Connection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.sql.ResultSet;

/**
 *
 * @author iwaya
 */
public class JasDAO {
   
    private Jas item;
    
    public void InsertItem(Jas item)throws SQLException{
        Jas itemJas = item;
        KategoriItem katagori = item.getKatagori();
        WarnaItem warna = item.getWarna();
        
        String sql ="INSERT INTO tb_produk_jas (nama_jas, id_kategori, harga_per_hari, nilai_ganti_rugi, deskripsi, id_warna, foto_jas) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try(Connection conn = DatabaseKoneksi.getKoneksi();
        PreparedStatement InsertJas = conn.prepareStatement(sql);){
            InsertJas.setString(1, itemJas.getNama());
            InsertJas.setInt(2, katagori.getId());
            InsertJas.setBigDecimal(3, itemJas.getHarga());
            InsertJas.setBigDecimal(4, itemJas.getNilaiGantiRugi());
            InsertJas.setString(5, itemJas.getDeskripsi());
            InsertJas.setInt(6, warna.getId());
            InsertJas.setString(7, itemJas.getFoto());
            
            InsertJas.executeUpdate();
        }
        
        
    }
    
    public List<Jas> GetAllJas()throws SQLException {
        List<Jas> jasList = new ArrayList<>();
        String sql = "SELECT tb_produk_jas.id_produk, tb_produk_jas.nama_jas, tb_produk_jas.harga_per_hari, tb_produk_jas.nilai_ganti_rugi, tb_produk_jas.deskripsi, tb_produk_jas.foto_jas, "
                + "tb_warna_jas.id_warna, tb_warna_jas.warna_jas, tb_kategori_jas.id_kategori, tb_kategori_jas.kategori "
                + "FROM tb_produk_jas "
                + "INNER JOIN tb_warna_jas ON tb_produk_jas.id_warna = tb_warna_jas.id_warna "
                + "INNER JOIN tb_kategori_jas ON tb_produk_jas.id_kategori = tb_kategori_jas.id_kategori ";
        try(Connection conn = DatabaseKoneksi.getKoneksi();
        Statement GetJas = conn.createStatement();
        ResultSet rs = GetJas.executeQuery(sql);){
            while(rs.next()){
                int jas_id = rs.getInt("id_produk");
                String nama_jas = rs.getString("nama_jas");
                String foto_jas = rs.getString("foto_jas");
                String deskripsi = rs.getString("deskripsi");
                BigDecimal harga_sewa = rs.getBigDecimal("harga_per_hari");
                BigDecimal nilai_ganti_rugi = rs.getBigDecimal("nilai_ganti_rugi");
                KategoriItem katagori = new KategoriItem(rs.getInt("id_kategori"), rs.getString("kategori"));
                WarnaItem warna = new WarnaItem(rs.getInt("id_warna"), rs.getString("warna_jas"));


                
                Jas jas = new Jas(jas_id, katagori, warna, nama_jas, harga_sewa, nilai_ganti_rugi, deskripsi, foto_jas);
                jasList.add(jas);
            }  
        }
        return jasList;
    }
    public void updateItem(Jas item)throws SQLException{
        Jas itemJas = item;
        KategoriItem katagori = item.getKatagori();
        WarnaItem warna = item.getWarna();
        
        String sql = "UPDATE tb_produk_jas SET "
            + "nama_jas = ?, "
            + "id_kategori = ?, "
            + "harga_per_hari = ?, "
            + "nilai_ganti_rugi = ?, "
            + "deskripsi = ?, "
            + "id_warna = ?, "
            + "foto_jas = ? "
            + "WHERE id_produk = ?";

            try (Connection conn = DatabaseKoneksi.getKoneksi();
             PreparedStatement updateJas = conn.prepareStatement(sql)) {

            updateJas.setString(1, item.getNama());
            updateJas.setInt(2, katagori.getId());
            updateJas.setBigDecimal(3, item.getHarga());
            updateJas.setBigDecimal(4, item.getNilaiGantiRugi());
            updateJas.setString(5, item.getDeskripsi());
            updateJas.setInt(6, warna.getId());
            updateJas.setString(7, item.getFoto());
            updateJas.setInt(8, item.getId()); // Menentukan baris mana yang di-update

            updateJas.executeUpdate();
        }
    
        
    
    }
    
    public void deleteItem(int id)throws SQLException{
        int produk_id = id;
   
        String sql = "DELETE FROM tb_produk_jas "
            + "WHERE id_produk = ?";
        
        try (Connection conn = DatabaseKoneksi.getKoneksi();
             PreparedStatement updateJas = conn.prepareStatement(sql)) {

            updateJas.setInt(1, produk_id); // Menentukan baris mana yang di-update
            updateJas.executeUpdate();
        }
    }
}
