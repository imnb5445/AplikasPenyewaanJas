/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Model;
import java.math.BigDecimal;

/**
 *
 * @author iwaya
 */
public class Jas {
    private int item_id;
    private KategoriItem katagori;
    private WarnaItem warna;
    private String nama;
    private BigDecimal harga_per_hari;
    private BigDecimal nilai_ganti_rugi;
    private String deskripsi;
    private String foto;
    
    
    public Jas(int id, KategoriItem katagori, WarnaItem warna, String nama, BigDecimal harga_sewa, BigDecimal nilai_ganti_rugi, String deskripsi, String foto){
        this.item_id = id;
        this.katagori = katagori;
        this.warna = warna;
        this.nama = nama;
        this.harga_per_hari = harga_sewa;
        this.nilai_ganti_rugi = nilai_ganti_rugi;
        this.deskripsi = deskripsi;
        this.foto = foto;
              
    }
    
    public Jas(KategoriItem katagori, WarnaItem warna, String nama, BigDecimal harga_sewa, BigDecimal nilai_ganti_rugi, String deskripsi, String foto){
        this.katagori = katagori;
        this.warna = warna;
        this.nama = nama;
        this.harga_per_hari = harga_sewa;
        this.nilai_ganti_rugi = nilai_ganti_rugi;
        this.deskripsi = deskripsi;
        this.foto = foto;
    }
    
    public int getId(){
        return item_id;
    }
    
    public String getNama(){
        return nama;
    }
    
    public BigDecimal getHarga(){
        return harga_per_hari;
    }
    
    public BigDecimal getNilaiGantiRugi(){
        return nilai_ganti_rugi;
    }
    
    public String getDeskripsi(){
        return deskripsi;
    }
    
    public KategoriItem getKatagori(){
        return katagori;
    }
    
    public WarnaItem getWarna(){
        return warna;
    }
    
    public String getFoto(){
        return foto;
    }
    
    @Override
    public String toString() {
        return this.nama; 
    }
}
