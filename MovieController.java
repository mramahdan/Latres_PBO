/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author RAMADHAN
 */
import java.util.List;
import model.Movie;
import model.MovieInterface;
import model.MovieImpl;

public class MovieController {

    MovieInterface dao = new MovieImpl();

    public void tambah(Movie m) {
        dao.insert(m);
    }

    public void update(Movie m) {
        dao.update(m);
    }

    public void delete(int id) {
        dao.delete(id);
    }

    public List<Movie> getData() {
        return dao.getAll();
    }
}
