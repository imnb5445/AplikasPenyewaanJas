/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Dao;
import aplikaspenyewaanjas.Model.Pelanggan;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author iwaya
 */
public class PelangganDAO {
    public Pelanggan InsertPelanggan(Pelanggan pelangganBaru)throws SQLException{
        String sql ="INSERT INTO `tb_pellangan`(`nama_lengkap`, `alamat`, `no_telpon`, `no_kartu_identitas`, `foto_kartu_identitas`, `foto_selfie`, `no_darurat`) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
         try(Connection conn = DatabaseKoneksi.getKoneksi();
        PreparedStatement InsertPelanggan = conn.prepareStatement(sql);){
            InsertPelanggan.setString(1, pelangganBaru.getNama());
            InsertPelanggan.setString(2, pelangganBaru.getAlamat());
            InsertPelanggan.setString(3, pelangganBaru.getTelpon());
            InsertPelanggan.setString(4, pelangganBaru.getNoKArtuIndentitas());
            InsertPelanggan.setString(5, pelangganBaru.getFotoKartu());
            InsertPelanggan.setString(6, pelangganBaru.getFotoSelfie());
            InsertPelanggan.setString(7, pelangganBaru.getNoDarurat());
            
            
            InsertPelanggan.executeUpdate();
            
             try (ResultSet generatedKeys = InsertPelanggan.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                int newId = generatedKeys.getInt(1);

                // Return a complete StokVarian object with the new MySQL ID
                return new Pelanggan(
                        newId,
                        pelangganBaru.getNama(),
                        pelangganBaru.getAlamat(),
                        pelangganBaru.getTelpon(),
                        pelangganBaru.getNoKArtuIndentitas(),
                        pelangganBaru.getFotoKartu(),
                        pelangganBaru.getFotoSelfie(),
                        pelangganBaru.getNoDarurat()
                );
            } else {
                throw new SQLException("Insert berhasil, tetapi gagal mendapatkan ID varian baru.");
            }
        }
        }
    }
}
