/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Model;

/**
 *
 * @author iwaya
 */
public class StatusKondisi {
    private int id;
    private String status;
    
    public StatusKondisi(String status){
        this.status = status;
    }
    
     public StatusKondisi(int id, String status){
        this.id = id;
        this.status = status;
    }
     
    public int getId(){
        return id;
    }
     
    public String getStatus(){
        return status;
    }
    
    @Override
    public String toString() {
        return this.status; 
    }
}
