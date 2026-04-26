/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import controller.TransaksiController;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.ResultSet;
/**
 *
 * @author M S I
 */
public class MainFrame extends JFrame {

    JTextField txtId = new JTextField();
    JTextField txtTanggal = new JTextField();
    JTextField txtKategori = new JTextField();
    JTextField txtJumlah = new JTextField();
    JTextField txtKet = new JTextField();

    JComboBox<String> cbJenis = new JComboBox<>(new String[]{"Pemasukan", "Pengeluaran"});

    JButton btnSimpan = new JButton("Simpan");
    JButton btnUpdate = new JButton("Update");
    JButton btnDelete = new JButton("Delete");

    JTable table = new JTable();
    DefaultTableModel model;

    TransaksiController controller = new TransaksiController();

    public MainFrame() {
        setTitle("Sistem Keuangan Pribadi");
        setSize(700, 400);
        setLayout(null);
        // setDefaultCloseOperation(EXIT_ON_CLOSE);

        // FORM
        txtId.setBounds(20, 20, 100, 25);
        txtId.setEditable(false); // ID auto
        
        txtTanggal.setBounds(20, 50, 150, 25);
        txtKategori.setBounds(20, 80, 150, 25);
        txtJumlah.setBounds(20, 110, 150, 25);
        txtKet.setBounds(20, 140, 150, 25);
        cbJenis.setBounds(20, 170, 150, 25);

        btnSimpan.setBounds(20, 210, 90, 30);
        btnUpdate.setBounds(120, 210, 90, 30);
        btnDelete.setBounds(220, 210, 90, 30);

        add(txtId);
        add(txtTanggal);
        add(txtKategori);
        add(txtJumlah);
        add(txtKet);
        add(cbJenis);
        add(btnSimpan);
        add(btnUpdate);
        add(btnDelete);

        // TABLE
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Tanggal");
        model.addColumn("Kategori");
        model.addColumn("Jenis");
        model.addColumn("Jumlah");
        model.addColumn("Keterangan");

        table.setModel(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(300, 20, 370, 300);
        add(scroll);

        // LOAD DATA
        loadTable();

        // CLICK TABLE → masuk ke form
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();

                txtId.setText(model.getValueAt(row, 0).toString());
                txtTanggal.setText(model.getValueAt(row, 1).toString());
                txtKategori.setText(model.getValueAt(row, 2).toString());
                cbJenis.setSelectedItem(model.getValueAt(row, 3).toString());
                txtJumlah.setText(model.getValueAt(row, 4).toString());
                txtKet.setText(model.getValueAt(row, 5).toString());
            }
        });

        // INSERT
        btnSimpan.addActionListener(e -> {
            try {
                if (txtTanggal.getText().isEmpty() || txtJumlah.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Data tidak boleh kosong!");
                    return;
                }

                controller.insert(
                    txtTanggal.getText(),
                    txtKategori.getText(),
                    cbJenis.getSelectedItem().toString(),
                    Double.parseDouble(txtJumlah.getText()),
                    txtKet.getText()
                );

                JOptionPane.showMessageDialog(null, "Data berhasil disimpan!");

                loadTable();
                clearForm();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "jumlah harus angka!");
            }
        });

        // UPDATE
        btnUpdate.addActionListener(e -> {
            try{
                if (txtId.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Pilih data dulu!");
                    return;
                }
            
                controller.update(
                    Integer.parseInt(txtId.getText()),
                    txtTanggal.getText(),
                    txtKategori.getText(),
                    cbJenis.getSelectedItem().toString(),
                    Double.parseDouble(txtJumlah.getText()),
                    txtKet.getText()
                );
            
                JOptionPane.showMessageDialog(null, "Data berhasil diupdate!");
               
                loadTable();
                clearForm();
            } catch (Exception ex){
               JOptionPane.showMessageDialog(null, "Jumlah harus angka!"); 
            }
        });

        // DELETE
        btnDelete.addActionListener(e -> {
            if (txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Pilih data dulu!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(null, "Yakin ingin hapus?");
            if (confirm == JOptionPane.YES_OPTION) {
                controller.delete(Integer.parseInt(txtId.getText()));

                JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");

                loadTable();
                clearForm();
            }
        });
    }
    // LOAD DATA KE TABLE
    public void loadTable() {
        model.setRowCount(0);
        try {
            ResultSet rs = controller.getAll();
            if (rs == null) {
                JOptionPane.showMessageDialog(null, "Koneksi database gagal!");
                return;
            }
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("tanggal"),
                    rs.getString("kategori"),
                    rs.getString("jenis"),
                    rs.getDouble("jumlah"),
                    rs.getString("keterangan")
                });
            }
        } catch (Exception e) {
            System.out.println("Load gagal: " + e.getMessage());
        }
    }

    // CLEAR FORM
    public void clearForm() {
        txtId.setText("");
        txtTanggal.setText("");
        txtKategori.setText("");
        txtJumlah.setText("");
        txtKet.setText("");
        cbJenis.setSelectedIndex(0);
    }
}
