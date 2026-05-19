/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author RAMADHAN
 */
import java.sql.*;
import java.util.*;
import database.Koneksi;

public class MovieImpl implements MovieInterface {

    Connection conn = Koneksi.getConnection();

    @Override
    public void insert(Movie m) {
        try {
            String sql = "INSERT INTO movie (judul, alur, penokohan, akting, nilai) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, m.getJudul());
            ps.setDouble(2, m.getAlur());
            ps.setDouble(3, m.getPenokohan());
            ps.setDouble(4, m.getAkting());
            ps.setDouble(5, m.getNilai());

            ps.executeUpdate();
            System.out.println("DATA MASUK DB");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Movie m) {
        try {
            String sql = "UPDATE movie SET judul=?, alur=?, penokohan=?, akting=?, nilai=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, m.getJudul());
            ps.setDouble(2, m.getAlur());
            ps.setDouble(3, m.getPenokohan());
            ps.setDouble(4, m.getAkting());
            ps.setDouble(5, m.getNilai());
            ps.setInt(6, m.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        try {
            String sql = "DELETE FROM movie WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Movie> getAll() {
        List<Movie> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM movie";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Movie m = new Movie();

                m.setId(rs.getInt("id"));
                m.setJudul(rs.getString("judul"));
                m.setAlur(rs.getDouble("alur"));
                m.setPenokohan(rs.getDouble("penokohan"));
                m.setAkting(rs.getDouble("akting"));

                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
