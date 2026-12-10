/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Model;

/**
 *
 * @author iwaya
 */
public class WarnaItem {
    private int warna_id;
    private String nama_warna;
    
    public WarnaItem(String warna){
        this.nama_warna = warna;
    }
    
    public WarnaItem(int id,String warna){
        this.warna_id = id;
        this.nama_warna = warna;
    }
    
    public int getId(){
        return warna_id;
    }
    
    public String getWarna(){
        return nama_warna;
    }
    
    @Override
    public String toString() {
        return this.nama_warna; 
    }
}
