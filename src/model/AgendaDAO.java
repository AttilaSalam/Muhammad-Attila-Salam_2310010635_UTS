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

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Agenda;

public class AgendaDAO {
     public List<Agenda> getAll() throws SQLException {
        List<Agenda> list = new ArrayList<>();
        String sql = "SELECT * FROM kegiatan ORDER BY tanggal, waktu";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Agenda a = new Agenda(
                        rs.getString("tanggal"),
                        rs.getString("waktu"),
                        rs.getString("judul"),
                        rs.getString("keterangan")
                );
                list.add(a);
            }
        }
        return list;
    }

    public void insert(Agenda a) throws SQLException {
        String sql = "INSERT INTO kegiatan (tanggal, waktu, judul, keterangan) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, a.getTanggal());
            pstmt.setString(2, a.getWaktu());
            pstmt.setString(3, a.getJudul());
            pstmt.setString(4, a.getKeterangan());
            pstmt.executeUpdate();
        }
    }

    public void update(Agenda oldA, Agenda newA) throws SQLException {
        String sql = "UPDATE kegiatan SET tanggal=?, waktu=?, judul=?, keterangan=? "
                + "WHERE tanggal=? AND waktu=? AND judul=? AND keterangan=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newA.getTanggal());
            pstmt.setString(2, newA.getWaktu());
            pstmt.setString(3, newA.getJudul());
            pstmt.setString(4, newA.getKeterangan());

            pstmt.setString(5, oldA.getTanggal());
            pstmt.setString(6, oldA.getWaktu());
            pstmt.setString(7, oldA.getJudul());
            pstmt.setString(8, oldA.getKeterangan());

            pstmt.executeUpdate();
        }
    }

    public void delete(Agenda a) throws SQLException {
        String sql = "DELETE FROM kegiatan WHERE tanggal=? AND waktu=? AND judul=? AND keterangan=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, a.getTanggal());
            pstmt.setString(2, a.getWaktu());
            pstmt.setString(3, a.getJudul());
            pstmt.setString(4, a.getKeterangan());
            pstmt.executeUpdate();
        }
    }
}
