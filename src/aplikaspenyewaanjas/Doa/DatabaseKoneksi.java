/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Doa;
import 
java.sql.Connection;
import 
java.sql.DriverManager; 
import java.sql.SQLException;

/**
 *
 * @author iwaya
 */
public class DatabaseKoneksi {
    private static Connection koneksi; 
    
    public static Connection getKoneksi() { 
        if (koneksi == null) { 
            try { 
                String url = "jdbc:mysql://localhost:3306/db_penyewaan_jas"; 
                String user = "root"; 
                String password = ""; 
                DriverManager.registerDriver(new 
                com.mysql.jdbc.Driver()); koneksi = DriverManager.getConnection(url, user, password); 
            } catch (SQLException t) { 
                System.out.println("Error Membuat Koneksi"); 
            } 
        } 
        return koneksi; 
    }
}
