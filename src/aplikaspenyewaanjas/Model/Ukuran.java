/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Model;

/**
 *
 * @author iwaya
 */
public class Ukuran {
    private int id;
    private String ukuran;
    
    public Ukuran(String ukuran){
        this.ukuran = ukuran;
    }
    
    public Ukuran(int id, String ukuran){
        this.id = id;
        this.ukuran = ukuran;
    }
    
    public int getId(){
        return id;
    }
    
    public String getUkuran(){
        return ukuran;
    }
    
    @Override
    public String toString() {
        return this.ukuran; 
    }
    
}
