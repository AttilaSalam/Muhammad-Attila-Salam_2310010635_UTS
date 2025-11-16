/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

/**
 *
 * @author DELL P60G
 */
public class Agenda {

    private String tanggal;
    private String waktu;
    private String judul;
    private String keterangan;

    public Agenda(String judul, String keterangan, String tanggal, String waktu) {
        this.tanggal = tanggal;
        this.waktu = waktu;
        this.judul = judul;
        this.keterangan = keterangan;
    }

    public String getTanggal() { return tanggal; }
    public String getWaktu() { return waktu; }
    public String getJudul() { return judul; }
    public String getKeterangan() { return keterangan; }

    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
    public void setWaktu(String waktu) { this.waktu = waktu; }
    public void setJudul(String judul) { this.judul = judul; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }
}
