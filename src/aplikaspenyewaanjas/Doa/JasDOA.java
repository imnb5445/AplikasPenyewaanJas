/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Doa;
import aplikaspenyewaanjas.Model.Jas;
import aplikaspenyewaanjas.Model.KatagoriItem;
import aplikaspenyewaanjas.Model.WarnaItem;
import java.sql.SQLException;
import java.sql.Statement; 
import java.sql.PreparedStatement;  
import java.sql.Connection;

/**
 *
 * @author iwaya
 */
public class JasDOA {
   
    private Jas item;
    
    public void InsertItem(Jas item)throws SQLException{
        Jas itemJas = item;
        KatagoriItem katagori = item.getKatagori();
        WarnaItem warna = item.getWarna();
        
        String sql ="INSERT INTO tb_produk_jas (nama_jas, id_kategori, harga_per_hari, nilai_ganti_rugi, deskripsi, id_warna) VALUES (?, ?, ?, ?, ?, ?)";
        try(Connection conn = DatabaseKoneksi.getKoneksi();
        PreparedStatement InsertJas = conn.prepareStatement(sql);){
            InsertJas.setString(1, itemJas.getNama());
            InsertJas.setInt(2, katagori.getId());
            InsertJas.setBigDecimal(3, itemJas.getHarga());
            InsertJas.setBigDecimal(4, itemJas.getNilaiGantiRugi());
            InsertJas.setString(1, itemJas.getDeskripsi());
            InsertJas.setInt(6, warna.getId());
        }
        
        
        
        
       
    }
}
