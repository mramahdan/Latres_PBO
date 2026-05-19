/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 *
 * @author RAMADHAN
 */
import java.util.List;

public interface MovieInterface {
    void insert(Movie m);
    void update(Movie m);
    void delete(int id);
    List<Movie> getAll();
}
