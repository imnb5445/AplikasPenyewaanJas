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
    private KatagoriItem katagori;
    private WarnaItem warna;
    private String nama;
    private BigDecimal harga_per_hari;
    private BigDecimal nilai_ganti_rugi;
    private String deskripsi;
    
    
    public Jas(int id, KatagoriItem katagori, WarnaItem warna, String nama, BigDecimal harga_sewa, BigDecimal nilai_ganti_rugi, String deskripsi){
        this.item_id = id;
        this.katagori = katagori;
        this.warna = warna;
        this.nama = nama;
        this.harga_per_hari = harga_sewa;
        this.nilai_ganti_rugi = nilai_ganti_rugi;
        this.deskripsi = deskripsi;
              
    }
    
    public Jas(KatagoriItem katagori, WarnaItem warna, String nama, BigDecimal harga_sewa, BigDecimal nilai_ganti_rugi, String deskripsi){
        this.katagori = katagori;
        this.warna = warna;
        this.nama = nama;
        this.harga_per_hari = harga_sewa;
        this.nilai_ganti_rugi = nilai_ganti_rugi;
        this.deskripsi = deskripsi;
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
    
    public KatagoriItem getKatagori(){
        return katagori;
    }
    
    public WarnaItem getWarna(){
        return warna;
    }
}
