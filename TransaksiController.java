/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import database.Koneksi;
import java.sql.*;

/**
 *
 * @author M S I
 */
public class TransaksiController {
    // GET ALL DATA
    public ResultSet getAll() {
    try {
        Connection conn = Koneksi.getConnection();
        String sql = "SELECT * FROM transaksi ORDER BY id DESC";
        PreparedStatement ps = conn.prepareStatement(sql);
        return ps.executeQuery();
    } catch (Exception e) {
        System.out.println("Gagal ambil data: " + e.getMessage());
        return null;
    }
}
    // INSERT DATA
    public boolean insert(String tanggal, String kategori, String jenis, double jumlah, String ket) {
        String sql = "INSERT INTO transaksi (tanggal, kategori, jenis, jumlah, keterangan) VALUES (?,?,?,?,?)";
        try (Connection conn = Koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tanggal);
            ps.setString(2, kategori);
            ps.setString(3, jenis);
            ps.setDouble(4, jumlah);
            ps.setString(5, ket);

            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Gagal insert: " + e.getMessage());
            return false;
        }
    }
    // UPDATE DATA
    public boolean update(int id, String tanggal, String kategori, String jenis, double jumlah, String ket) {
        String sql = "UPDATE transaksi SET tanggal=?, kategori=?, jenis=?, jumlah=?, keterangan=? WHERE id=?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tanggal);
            ps.setString(2, kategori);
            ps.setString(3, jenis);
            ps.setDouble(4, jumlah);
            ps.setString(5, ket);
            ps.setInt(6, id);

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Gagal update: " + e.getMessage());
            return false;
        }
    }
    
    // DELETE DATA
    public boolean delete(int id) {
        String sql = "DELETE FROM transaksi WHERE id=?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Gagal delete: " + e.getMessage());
            return false;
        }
    }
}

    //public void delete(int id) {
        //try {
            //Connection conn = Koneksi.getConnection();
            //String sql = "DELETE FROM transaksi WHERE id=?";
            //PreparedStatement ps = conn.prepareStatement(sql);

            //ps.setInt(1, id);
            //ps.executeUpdate();
        //} catch (Exception e) {
            //System.out.println("Gagal delete: " + e.getMessage());
        //}
    //}
    
    //public void update(int id, String tanggal, String kategori, String jenis, double jumlah, String ket) {
        //try {
            //Connection conn = Koneksi.getConnection();
            //String sql = "UPDATE transaksi SET tanggal=?, kategori=?, jenis=?, jumlah=?, keterangan=? WHERE id=?";
            //PreparedStatement ps = conn.prepareStatement(sql);

            //ps.setString(1, tanggal);
            //ps.setString(2, kategori);
            //ps.setString(3, jenis);
            //ps.setDouble(4, jumlah);
            //ps.setString(5, ket);
            //ps.setInt(6, id);

            //ps.executeUpdate();
       // } catch (Exception e) {
           // System.out.println("Gagal update: " + e.getMessage());
       // }
  // }
//}


