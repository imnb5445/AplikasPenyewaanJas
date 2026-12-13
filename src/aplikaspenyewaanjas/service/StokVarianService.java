/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.service;

import aplikaspenyewaanjas.Dao.StokVarianDAO;
import aplikaspenyewaanjas.Model.Jas;
import aplikaspenyewaanjas.Model.StatusKondisi;
import aplikaspenyewaanjas.Model.StokVarian;
import aplikaspenyewaanjas.Model.Ukuran;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author iwaya
 */
public class StokVarianService {
    private StokVarianDAO varianDao = new StokVarianDAO();
    
    public void InsertVarian(Jas jas, Ukuran ukuran, String fotoUrl, String kodeProduk)throws Exception{
        StatusKondisi tersedia = new StatusKondisi(1, "tersedia");
        if(jas == null){
            throw new IllegalArgumentException("Jas tidak boleh kosong");
        }
        
        if(ukuran == null){
            throw new IllegalArgumentException("Ukuran tidak boleh kosong");
        }
          
        if(fotoUrl == null || fotoUrl.trim().isEmpty()){
            // Ingat Ganti Ini Menjadi Exeption Custom
            throw new IllegalArgumentException("Foto belum dimasukan");
        }
         
        if(kodeProduk == null || kodeProduk.trim().isEmpty()){
            // Ingat Ganti Ini Menjadi Exeption Custom
            throw new IllegalArgumentException("Kode produk tidak boleh kosong");
        }
        
        try{
            StokVarian varianBaru = new StokVarian(jas, ukuran, tersedia, fotoUrl, kodeProduk);
            varianDao.InsertVarian(varianBaru);
            
            
        }catch(SQLException e){
            if(e.getErrorCode() ==1062){
                //ini Ingat ganti
                throw new IllegalArgumentException("Jas Sudah Ada Di Database.");
            }
            throw new Exception("Database error: " + e.getMessage());
        }
    }
    
    public void UpdateVarian(int id, Jas jas, Ukuran ukuran,StatusKondisi status, String fotoUrl, String kodeProduk)throws Exception{
        StatusKondisi tersedia = new StatusKondisi(1, "tersedia");
             
        if(jas == null){
            throw new IllegalArgumentException("Jas tidak boleh kosong");
        }
        
        if(ukuran == null){
            throw new IllegalArgumentException("Ukuran tidak boleh kosong");
        }
        
        if(status == null){
            throw new IllegalArgumentException("Status tidak boleh kosong");
        }
          
        if(fotoUrl == null || fotoUrl.trim().isEmpty()){
            // Ingat Ganti Ini Menjadi Exeption Custom
            throw new IllegalArgumentException("Foto belum dimasukan");
        }
         
        if(kodeProduk == null || kodeProduk.trim().isEmpty()){
            // Ingat Ganti Ini Menjadi Exeption Custom
            throw new IllegalArgumentException("Kode produk tidak boleh kosong");
        }
        
        try{
            StokVarian varianBaru = new StokVarian(id, jas, ukuran, status, fotoUrl, kodeProduk);
            varianDao.UpdateVarian(varianBaru);
            
            
        }catch(SQLException e){
            if(e.getErrorCode() ==1062){
                //ini Ingat ganti
                throw new IllegalArgumentException("Jas Sudah Ada Di Database.");
            }
            throw new Exception("Database error: " + e.getMessage());
        }
    }
    
    public List<StokVarian> GetAllVarian() throws Exception{
        try{
            return varianDao.getAllStokVarian();
        }catch(SQLException e){
            throw new Exception("Varian Tidak Bisa Di Load: " + e.getMessage());
        }
    }
    
    public void DeleteVarian(int id) throws Exception{
        try{
            varianDao.deleteVarian(id);
        }catch(SQLException e){
            throw new Exception("Varian Tidak Bisa Di Hapus: " + e.getMessage());
        }
    }
}
