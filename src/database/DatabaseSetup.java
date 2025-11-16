/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package database;

/**
 *
 * @author DELL P60G
 */

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSetup {
    public static void initializeDatabase() {
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();

            String sql = "CREATE TABLE IF NOT EXISTS kegiatan ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "tanggal TEXT NOT NULL,"
                    + "waktu TEXT NOT NULL,"
                    + "judul TEXT NOT NULL,"
                    + "keterangan TEXT"
                    + ");";

            stmt.execute(sql);
            stmt.close();

            System.out.println("Tabel 'kegiatan' siap digunakan.");

        } catch (SQLException e) {
            System.out.println("Gagal membuat tabel: " + e.getMessage());
        }
    }
}
