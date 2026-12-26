package id.ac.uniska.pbo2.siperpus.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Koneksi MySQL Laragon. Sesuaikan USER dan SANDI bila berbeda. */
public final class Database {
    private static final String URL = System.getProperty("db.url", "jdbc:mysql://localhost:3306/pbo2_perpustakaan");
    private static final String USER = System.getProperty("db.user", "root");
    private static final String SANDI = System.getProperty("db.pass", "");
    private Database() { }
    public static Connection buka() throws SQLException {
        return DriverManager.getConnection(URL, USER, SANDI);
    }
}
