/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.service;
import aplikaspenyewaanjas.Dao.JasDAO;
import aplikaspenyewaanjas.Model.Jas;
import aplikaspenyewaanjas.Model.KategoriItem;
import aplikaspenyewaanjas.Model.WarnaItem;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;


/**
 *
 * @author iwaya
 */
public class JasService {
    private JasDAO jasDoa = new JasDAO ();
    

    public void updateJas(int id, KategoriItem katagori, WarnaItem warna, String namaJas, BigDecimal hargaSewa, BigDecimal nilaiGantiRugi, String deskripsi, String foto)throws Exception{
        if(namaJas == null || namaJas.trim().isEmpty()){
            // Ingat Ganti Ini Menjadi Exeption Custom
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        }
        
        if(katagori == null || warna == null){
            throw new IllegalArgumentException("Kategori dan warna tidak boleh kosong");
        }
        
        if(hargaSewa == null || hargaSewa.compareTo(BigDecimal.ZERO) < 0){
            // Ingat Ganti Ini Menjadi Exeption Custom
            throw new IllegalArgumentException("Harga Per Sewa tidak boleh kosong atau kurang dari 0");
        }
        
        if(nilaiGantiRugi == null || nilaiGantiRugi.compareTo(BigDecimal.ZERO) < 0){
            // Ingat Ganti Ini Menjadi Exeption Custom
            throw new IllegalArgumentException("Nilai ganti rugi tidak boleh kosong atau kurang dari 0");
        }
        
        if(deskripsi == null || deskripsi.trim().isEmpty()){
            // Ingat Ganti Ini Menjadi Exeption Custom
            throw new IllegalArgumentException("deskripsi tidak boleh kosong");
        }
        
        try{
            Jas jasBaru = new Jas(id, katagori, warna, namaJas.trim(), hargaSewa, nilaiGantiRugi, deskripsi, foto);
            jasDoa.updateItem(jasBaru);
            
            
        }catch(SQLException e){
            if(e.getErrorCode() ==1062){
                //ini Ingat ganti
                throw new IllegalArgumentException("Jas Sudah Ada Di Database.");
            }
            throw new Exception("Database error: " + e.getMessage());
        }
    }
    
    public void insertJas(KategoriItem katagori, WarnaItem warna, String namaJas, BigDecimal hargaSewa, BigDecimal nilaiGantiRugi, String deskripsi, String foto)throws Exception{
        if(namaJas == null || namaJas.trim().isEmpty()){
            // Ingat Ganti Ini Menjadi Exeption Custom
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        }
        
        if(katagori == null || warna == null){
            throw new IllegalArgumentException("Kategori dan warna tidak boleh kosong");
        }
        
        if(hargaSewa == null || hargaSewa.compareTo(BigDecimal.ZERO) < 0){
            // Ingat Ganti Ini Menjadi Exeption Custom
            throw new IllegalArgumentException("Harga Per Sewa tidak boleh kosong atau kurang dari 0");
        }
        
        if(nilaiGantiRugi == null || nilaiGantiRugi.compareTo(BigDecimal.ZERO) < 0){
            // Ingat Ganti Ini Menjadi Exeption Custom
            throw new IllegalArgumentException("Nilai ganti rugi tidak boleh kosong atau kurang dari 0");
        }
        
        if(deskripsi == null || deskripsi.trim().isEmpty()){
            // Ingat Ganti Ini Menjadi Exeption Custom
            throw new IllegalArgumentException("deskripsi tidak boleh kosong");
        }
        
        try{
            Jas jasBaru = new Jas(katagori, warna, namaJas.trim(), hargaSewa, nilaiGantiRugi, deskripsi, foto);
            jasDoa.InsertItem(jasBaru);
            
            
        }catch(SQLException e){
            if(e.getErrorCode() ==1062){
                //ini Ingat ganti
                throw new IllegalArgumentException("Jas Sudah Ada Di Database.");
            }
            throw new Exception("Database error: " + e.getMessage());
        }
    }
    
    public List<Jas> getJas() throws Exception{
        try{
            return jasDoa.GetAllJas();
        }catch(SQLException e){
            throw new Exception("Jas Tidak Bisa Di Load: " + e.getMessage());
        }
    }
    
    public void deleteJas(int id) throws Exception{
        try{
            jasDoa.deleteItem(id);
        }catch(SQLException e){
            throw new Exception("Jas tidak bisa dihapus " + e.getMessage());
        }
    }
}
