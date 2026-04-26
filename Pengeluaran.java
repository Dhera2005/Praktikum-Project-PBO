/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author M S I
 */
public class Pengeluaran extends Transaksi {

    public Pengeluaran(int id, String tanggal, String kategori, double jumlah, String keterangan) {
        super(id, tanggal, kategori, jumlah, keterangan);
    }

    @Override
    public String getJenis() {
        return "Pengeluaran";
    }
}
