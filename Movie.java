/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author RAMADHAN
 */
public class Movie {

    private int id;
    private String judul;
    private double alur, penokohan, akting;

    public Movie() {}

    public Movie(String judul, double alur, double penokohan, double akting) {
        this.judul = judul;
        this.alur = alur;
        this.penokohan = penokohan;
        this.akting = akting;
    }

    public double getNilai() {
        return (alur + penokohan + akting) / 3;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getJudul() { return judul; }
    public double getAlur() { return alur; }
    public double getPenokohan() { return penokohan; }
    public double getAkting() { return akting; }

    public void setJudul(String judul) { this.judul = judul; }
    public void setAlur(double alur) { this.alur = alur; }
    public void setPenokohan(double penokohan) { this.penokohan = penokohan; }
    public void setAkting(double akting) { this.akting = akting; }
}
