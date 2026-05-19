/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author RAMADHAN
 */
import controller.MovieController;
import model.Movie;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

public class MovieView extends JFrame {

    JTextField tfJudul = new JTextField();
    JTextField tfAlur = new JTextField();
    JTextField tfPenokohan = new JTextField();
    JTextField tfAkting = new JTextField();

    JTable table;
    DefaultTableModel model;

    MovieController controller = new MovieController();
    int selectedId = -1;

    public MovieView() {

        setTitle("Data Movie");
        setSize(700, 400);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // LABEL
        JLabel l1 = new JLabel("Judul");
        l1.setBounds(400, 20, 100, 20);
        add(l1);
        tfJudul.setBounds(400, 40, 200, 20);
        add(tfJudul);

        JLabel l2 = new JLabel("Alur");
        l2.setBounds(400, 70, 100, 20);
        add(l2);
        tfAlur.setBounds(400, 90, 200, 20);
        add(tfAlur);

        JLabel l3 = new JLabel("Penokohan");
        l3.setBounds(400, 120, 100, 20);
        add(l3);
        tfPenokohan.setBounds(400, 140, 200, 20);
        add(tfPenokohan);

        JLabel l4 = new JLabel("Akting");
        l4.setBounds(400, 170, 100, 20);
        add(l4);
        tfAkting.setBounds(400, 190, 200, 20);
        add(tfAkting);

        // BUTTON
        JButton btnTambah = new JButton("Tambah");
        btnTambah.setBounds(400, 220, 90, 25);
        add(btnTambah);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(510, 220, 90, 25);
        add(btnUpdate);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(400, 260, 200, 25);
        add(btnDelete);

        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(400, 300, 200, 25);
        add(btnClear);

        // TABLE
        model = new DefaultTableModel(
                new String[]{"ID","Judul","Alur","Penokohan","Akting","Nilai"},0
        );

        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(10, 20, 350, 300);
        add(sp);

        loadTable();

        // 🔥 TAMBAH
        btnTambah.addActionListener(e -> {
            try {
                Movie m = new Movie(
                        tfJudul.getText(),
                        Double.parseDouble(tfAlur.getText()),
                        Double.parseDouble(tfPenokohan.getText()),
                        Double.parseDouble(tfAkting.getText())
                );

                controller.tambah(m);

                JOptionPane.showMessageDialog(this,
                        "Data Movie Berhasil Ditambahkan",
                        "Sukses",
                        JOptionPane.INFORMATION_MESSAGE);

                loadTable();
                clear();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Input tidak valid!");
            }
        });

        // 🔥 UPDATE
        btnUpdate.addActionListener(e -> {
            try {
                Movie m = new Movie(
                        tfJudul.getText(),
                        Double.parseDouble(tfAlur.getText()),
                        Double.parseDouble(tfPenokohan.getText()),
                        Double.parseDouble(tfAkting.getText())
                );

                m.setId(selectedId);
                controller.update(m);

                JOptionPane.showMessageDialog(this,
                        "Data Movie Berhasil Diupdate",
                        "Sukses",
                        JOptionPane.INFORMATION_MESSAGE);

                loadTable();
                clear();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Pilih data dulu!");
            }
        });

        // 🔥 DELETE
        btnDelete.addActionListener(e -> {

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Yakin ingin menghapus data?",
                    "Konfirmasi",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                controller.delete(selectedId);

                JOptionPane.showMessageDialog(this,
                        "Data Movie Berhasil Dihapus",
                        "Sukses",
                        JOptionPane.INFORMATION_MESSAGE);

                loadTable();
                clear();
            }
        });

        // 🔥 CLEAR
        btnClear.addActionListener(e -> clear());

        // 🔥 KLIK TABEL
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();

                selectedId = Integer.parseInt(model.getValueAt(row,0).toString());

                tfJudul.setText(model.getValueAt(row,1).toString());
                tfAlur.setText(model.getValueAt(row,2).toString());
                tfPenokohan.setText(model.getValueAt(row,3).toString());
                tfAkting.setText(model.getValueAt(row,4).toString());
            }
        });

        setVisible(true);
    }

    // LOAD TABLE
    void loadTable() {
        model.setRowCount(0);

        List<Movie> list = controller.getData();

        for (Movie m : list) {
            model.addRow(new Object[]{
                    m.getId(),
                    m.getJudul(),
                    m.getAlur(),
                    m.getPenokohan(),
                    m.getAkting(),
                    m.getNilai()
            });
        }
    }

    // CLEAR INPUT
    void clear() {
        tfJudul.setText("");
        tfAlur.setText("");
        tfPenokohan.setText("");
        tfAkting.setText("");
        selectedId = -1;
    }

    public static void main(String[] args) {
        new MovieView();
    }
}