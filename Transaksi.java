/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author M S I
 */
public abstract class Transaksi {
        public Transaksi(int id, String tanggal, String kategori, double jumlah, String keterangan) {
        this.id = id;
        this.tanggal = tanggal;
        this.kategori = kategori;
        this.jumlah = jumlah;
        this.keterangan = keterangan;
    }
    public int getId() {
        return id;
    }
    public String getTanggal() {
        return tanggal;
    }
    public String getKategori() {
        return kategori;
    }
    public String getKeterangan() {
        return keterangan;
    }
    
    protected int id;
    protected String tanggal, kategori, keterangan;
    protected double jumlah;

    public abstract String getJenis();

    public double getJumlah() {
        return jumlah;
    }
}
