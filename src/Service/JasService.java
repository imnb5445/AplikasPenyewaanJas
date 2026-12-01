/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;
import aplikaspenyewaanjas.Doa.JasDOA;
import aplikaspenyewaanjas.Model.Jas;
import aplikaspenyewaanjas.Model.KatagoriItem;
import aplikaspenyewaanjas.Model.WarnaItem;
import java.math.BigDecimal;
import java.sql.SQLException;


/**
 *
 * @author iwaya
 */
public class JasService {
    private JasDOA jasDoa = new JasDOA ();
    
    public void insertJas(KatagoriItem katagori, WarnaItem warna, String namaJas, BigDecimal hargaSewa, BigDecimal nilaiGantiRugi, String deskripsi)throws Exception{
        if(namaJas == null || namaJas.trim().isEmpty()){
            // Ingat Ganti Ini Menjadi Exeption Custom
            throw new IllegalArgumentException("Nama tidak boleh kosong");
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
            Jas jasBaru = new Jas(katagori, warna, namaJas.trim(), hargaSewa, nilaiGantiRugi, deskripsi);
            jasDoa.InsertItem(jasBaru);
            
            
        }catch(SQLException e){
            if(e.getErrorCode() ==1062){
                //ini Ingat ganti
                throw new IllegalArgumentException("Jas Sudah Ada Di Database.");
            }
            throw new Exception("Database error: " + e.getMessage());
        }
    }
}
