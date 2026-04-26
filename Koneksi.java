/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author M S I
 */
public class Koneksi {
    private static Connection conn;
    public static Connection getConnection() {
        if (conn == null){
            try {
                // LOAD DRIVER (PENTING BANGET)
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                String url = "jdbc:mysql://localhost:3306/keuangan?useSSL=false&serverTimezone=UTC";
                String user = "root";
                String pass = "";
                
                conn = DriverManager.getConnection(url, user, pass);
                
                System.out.println("Koneksi berhasil!");
            }catch (Exception e) {
                System.out.println("Koneksi gagal: " + e.getMessage());
            }
        }
        return conn;
    }
}
