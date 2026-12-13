/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Dao;

import aplikaspenyewaanjas.Model.Jas;
import aplikaspenyewaanjas.Model.KategoriItem;
import aplikaspenyewaanjas.Model.StatusKondisi;
import aplikaspenyewaanjas.Model.StokVarian;
import aplikaspenyewaanjas.Model.Ukuran;
import aplikaspenyewaanjas.Model.WarnaItem;
import java.sql.Statement; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author iwaya
 */
public class StokVarianDAO {
    
    public void UpdateVarian(StokVarian varianJas)throws SQLException{
        StokVarian varian = varianJas;
        StatusKondisi status = varian.getStatus();
        Ukuran ukuran = varian.getUkuran();
        Jas itemJas = varian.getJas();
        
        String sql ="UPDATE `tb_stok_varian` "
                + "SET `id_produk_jas`= ?,`id_ukuran`= ?,`id_status_kondisi`= ?,`img_varian`= ? "
                + "WHERE id_varian = ?;";
        try(Connection conn = DatabaseKoneksi.getKoneksi();
        PreparedStatement InsertJas = conn.prepareStatement(sql);){
            InsertJas.setInt(1, itemJas.getId());
            InsertJas.setInt(2, ukuran.getId());
            InsertJas.setInt(3, status.getId());
            InsertJas.setString(4, varian.getFoto());
            InsertJas.setInt(5, varian.getIdStok());
            
            InsertJas.executeUpdate();
        }
    }
    
    public void InsertVarian(StokVarian varianJas)throws SQLException{
        StokVarian varianBaru = varianJas;
        StatusKondisi status = varianBaru.getStatus();
        Ukuran ukuran = varianBaru.getUkuran();
        Jas itemJas = varianBaru.getJas();
        
        String sql ="INSERT INTO `tb_stok_varian`( `id_produk_jas`, `id_ukuran`, `id_status_kondisi`, `img_varian`, `kode_barang`) "
                + "VALUES (?, ?, ?, ?, ?)";
        try(Connection conn = DatabaseKoneksi.getKoneksi();
        PreparedStatement InsertJas = conn.prepareStatement(sql);){
            InsertJas.setInt(1, itemJas.getId());
            InsertJas.setInt(2, ukuran.getId());
            InsertJas.setInt(3, status.getId());
            InsertJas.setString(4, varianBaru.getFoto());
            InsertJas.setString(5, varianBaru.getKodeBarang());
            
            InsertJas.executeUpdate();
        }
    }
    
    public List<StokVarian> getAllStokVarian() throws SQLException {
    List<StokVarian> list = new ArrayList<>();

    String sql = "SELECT s.id_varian, s.kode_barang, s.img_varian AS foto_stok, "
        + "p.id_produk, p.nama_jas, p.harga_per_hari, p.nilai_ganti_rugi, p.deskripsi, p.foto_jas, "
        + "w.id_warna, w.warna_jas, "
        + "k.id_kategori, k.kategori, "
        + "u.id_ukuran, u.ukuran, "
        + "sk.id_kondisi_varian, sk.kondisi "
        + "FROM tb_stok_varian s "
        + "INNER JOIN tb_produk_jas p ON s.id_produk_jas = p.id_produk "
        + "INNER JOIN tb_warna_jas w ON p.id_warna = w.id_warna "
        + "INNER JOIN tb_kategori_jas k ON p.id_kategori = k.id_kategori "
        + "INNER JOIN tb_ukuran u ON s.id_ukuran = u.id_ukuran "
        + "INNER JOIN tb_kondisi_varian sk ON s.id_status_kondisi = sk.id_kondisi_varian";

    try (Connection conn = DatabaseKoneksi.getKoneksi();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            // 1. Build Warna and Kategori from tb_produk_jas joins
            KategoriItem katagori = new KategoriItem(
                    rs.getInt("id_kategori"),
                    rs.getString("kategori")
            );
            WarnaItem warna = new WarnaItem(
                    rs.getInt("id_warna"),
                    rs.getString("warna_jas")
            );

            // 2. Build Jas
            Jas jas = new Jas(
                    rs.getInt("id_produk"),
                    katagori,
                    warna,
                    rs.getString("nama_jas"),
                    rs.getBigDecimal("harga_per_hari"),
                    rs.getBigDecimal("nilai_ganti_rugi"),
                    rs.getString("deskripsi"),
                    rs.getString("foto_jas")
            );

            // 3. Build Ukuran and StatusKondisi
            Ukuran ukuran = new Ukuran(
                    rs.getInt("id_ukuran"),
                    rs.getString("ukuran")
            );
            StatusKondisi status = new StatusKondisi(
                    rs.getInt("id_kondisi_varian"),
                    rs.getString("kondisi")
            );

            // 4. Combine everything into StokVarianJas
            StokVarian stok = new StokVarian(
                    rs.getInt("id_varian"),
                    jas,
                    ukuran,
                    status,
                    rs.getString("foto_stok"),
                    rs.getString("kode_barang")
            );

            list.add(stok);
        }
    }
    return list;
    }
    
    public void deleteVarian(int id)throws SQLException{
        int varian_id = id;
   
        String sql = "DELETE FROM tb_stok_varian "
            + "WHERE id_produk_jas = ?";
        
        try (Connection conn = DatabaseKoneksi.getKoneksi();
             PreparedStatement updateVarian = conn.prepareStatement(sql)) {

            updateVarian.setInt(1, varian_id); // Menentukan baris mana yang di-update
            updateVarian.executeUpdate();
        }
    }

}
