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
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static Connection conn;

    public static Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            try {
                Class.forName("org.sqlite.JDBC");
                String url = "jdbc:sqlite:agenda.db";
                conn = DriverManager.getConnection(url);

                System.out.println("DATABASE DIPAKAI: " + 
                    new java.io.File("agenda.db").getAbsolutePath());

            } catch (ClassNotFoundException e) {
                throw new SQLException("SQLite driver tidak ditemukan!", e);
            }
        }
        return conn;
    }
}
