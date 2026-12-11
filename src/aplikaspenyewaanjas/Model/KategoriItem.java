/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Model;

/**
 *
 * @author iwaya
 */
public class KategoriItem {
    private int id;
    private String katagori;
    
    public KategoriItem(String katagori) {
        this.katagori = katagori;
    }
    
    public KategoriItem(int id, String katagori) {
        this.id = id;
        this.katagori = katagori;
    }
    
    public int getId(){
        return id;
    }
    
    public String getKatagori(){
        return katagori;
    }
    
    @Override
    public String toString() {
        return this.katagori; 
    }
}
