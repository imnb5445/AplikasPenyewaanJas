/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Model;

/**
 *
 * @author iwaya
 */
public class Pelanggan {
    int id;
    String nama;
    String alamat;
    String telpon;
    String no_kartu_identitas;
    String foto_kartu;
    String foto_selfie;
    String no_darurat;

    
    public Pelanggan(String nama, String alamat, String telpon, String kartu, String foto_kartu, String selfie, String darurat){
        this.nama = nama;
        this.alamat = alamat;
        this.telpon = telpon;
        this.no_kartu_identitas = kartu;
        this.foto_kartu = foto_kartu;
        this.foto_selfie = selfie;
        this.no_darurat = darurat;
    }
    
    public Pelanggan(int id, String nama, String alamat, String telpon, String kartu, String foto_kartu, String selfie, String darurat){
        this.id = id;
        this.nama = nama;
        this.alamat = alamat;
        this.telpon = telpon;
        this.no_kartu_identitas = kartu;
        this.foto_kartu = foto_kartu;
        this.foto_selfie = selfie;
        this.no_darurat = darurat;
    }
    
    public int getId(){
        return id;
    }
    
    public String getNama(){
        return nama;
    }
    
    public String getAlamat(){
        return alamat;
    }
    
    public String getTelpon(){
        return telpon;
    }
    
    public String getNoKArtuIndentitas(){
        return no_kartu_identitas;
    }
    
    public String getFotoKartu(){
        return foto_kartu;
    }
    
    public String getFotoSelfie(){
        return foto_selfie;
    }
    
    public String getNoDarurat(){
        return no_darurat;
    }
}
