package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;

/**
 * Latihan Mandiri P11: operasi CRUD tabel anggota.
 * Semua method memakai PreparedStatement dan try-with-resources.
 * Anggota uji ditambahkan lalu dihapus lagi, sehingga program dapat dijalankan berulang kali.
 */
public class CrudAnggotaKonsol {

    private static final String NPM_UJI = "2410099999";

    public static void main(String[] args) throws SQLException {
        tampilkanSemua();

        int id = tambah(NPM_UJI, "Anggota Uji", "Teknik Informatika", "uji@contoh.com");
        System.out.println("\nAnggota baru disimpan dengan id " + id);

        cariNama("uji");
        ubahEmail(NPM_UJI, "uji.baru@contoh.com");
        cariNama("uji");
        hapusNpm(NPM_UJI);

        tampilkanSemua();

        // Percobaan tambahan: anggota yang sudah punya data peminjaman tidak boleh dihapus
        percobaanHapusAnggotaBerelasi();
    }

    /** CREATE: menyimpan anggota baru dan mengembalikan id yang dibuat MySQL. */
    static int tambah(String npm, String nama, String prodi, String email)
            throws SQLException {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql,
                     Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, prodi);
            if (email == null) {
                ps.setNull(4, Types.VARCHAR); // kolom email boleh NULL
            } else {
                ps.setString(4, email);
            }
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return kunci.getInt(1);
            }
        }
    }

    /** READ: menampilkan NPM, nama, dan prodi, diurutkan berdasarkan NPM. */
    static void tampilkanSemua() throws SQLException {
        String sql = "SELECT npm, nama, prodi FROM anggota ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\nDaftar anggota:");
            while (rs.next()) {
                System.out.printf("  %-10s %-18s %s%n", rs.getString("npm"),
                        rs.getString("nama"), rs.getString("prodi"));
            }
        }
    }

    /** READ dengan parameter: mencari anggota yang namanya mengandung kata tertentu. */
    static void cariNama(String kata) throws SQLException {
        String sql = "SELECT npm, nama, prodi, email FROM anggota WHERE nama LIKE ? ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + kata + "%");
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\nHasil pencarian nama \"" + kata + "\":");
                while (rs.next()) {
                    System.out.printf("  %-10s %-18s %-20s %s%n", rs.getString("npm"),
                            rs.getString("nama"), rs.getString("prodi"), rs.getString("email"));
                }
            }
        }
    }

    /** UPDATE: mengubah email berdasarkan NPM dan mencetak jumlah baris terpengaruh. */
    static void ubahEmail(String npm, String emailBaru) throws SQLException {
        String sql = "UPDATE anggota SET email = ? WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emailBaru);
            ps.setString(2, npm);
            int baris = ps.executeUpdate();
            System.out.println("\nEmail diubah, baris terpengaruh: " + baris);
        }
    }

    /** DELETE: menghapus anggota berdasarkan NPM. */
    static void hapusNpm(String npm) throws SQLException {
        String sql = "DELETE FROM anggota WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, npm);
            int baris = ps.executeUpdate();
            System.out.println("\nAnggota dihapus, baris terpengaruh: " + baris);
        }
    }

    /**
     * Mencoba menghapus anggota 2410010001 (Siti Rahmah) yang punya riwayat peminjaman.
     * MySQL menolak karena constraint FOREIGN KEY fk_peminjaman_anggota.
     */
    static void percobaanHapusAnggotaBerelasi() {
        System.out.println("\nPercobaan menghapus anggota 2410010001:");
        try {
            hapusNpm("2410010001");
        } catch (SQLException e) {
            System.out.println("Ditolak MySQL: " + e.getMessage());
        }
    }
}
