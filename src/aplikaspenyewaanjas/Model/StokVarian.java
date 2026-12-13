/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Model;


/**
 *
 * @author iwaya
 */
public class StokVarian {
    private int id;
    private Jas jas;
    private Ukuran ukuran;
    private StatusKondisi status;
    private String foto;
    private String kodeBarang;
    
    public StokVarian(Jas jas, Ukuran ukuran, StatusKondisi status, String foto, String kodeBarang) {
        this.jas = jas;
        this.ukuran = ukuran;
        this.status = status;
        this.foto = foto;
        this.kodeBarang = kodeBarang;
    }
    
    
    
    
   public StokVarian(int idStok, Jas jas, Ukuran ukuran, StatusKondisi status, String foto, String kodeBarang) {
        this.id = idStok;
        this.jas = jas;
        this.ukuran = ukuran;
        this.status = status;
        this.foto = foto;
        this.kodeBarang = kodeBarang;
    }

    public int getIdStok(){ 
        return id; 
    }
    public Jas getJas() { 
        return jas; 
    }
    public Ukuran getUkuran() {
        return ukuran; 
    }
    public StatusKondisi getStatus() {
        return status; 
    }
    public String getFoto() {
        return foto; 
    }
    public String getKodeBarang() {
        return kodeBarang; 
    }
    
    @Override
    public String toString() {
        return this.kodeBarang; 
    }
}

