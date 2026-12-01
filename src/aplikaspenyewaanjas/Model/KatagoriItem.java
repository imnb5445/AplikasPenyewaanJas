/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Model;

/**
 *
 * @author iwaya
 */
public class KatagoriItem {
    private int id;
    private String katagori;
    
    public KatagoriItem(String katagori) {
        this.katagori = katagori;
    }
    
    public KatagoriItem(int id, String katagori) {
        this.id = id;
        this.katagori = katagori;
    }
    
    public int getId(){
        return id;
    }
    
    public String getKatagori(){
        return katagori;
    }
}
