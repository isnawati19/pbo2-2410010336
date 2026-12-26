package id.ac.uniska.pbo2.siperpus.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.model.Anggota;

public class AnggotaDaoJdbc implements AnggotaDao {
    @Override public List<Anggota> semua() {
        try (Connection c = Database.buka();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM anggota ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            List<Anggota> hasil = new ArrayList<>();
            while (rs.next()) {
                hasil.add(baca(rs));
            }
            return hasil;
        } catch (SQLException e) {
            throw new DataAksesException("Data anggota gagal dibaca.", e);
        }
    }
    @Override public Anggota cariId(int id) {
        try (Connection c = Database.buka();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM anggota WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? baca(rs) : null;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data anggota gagal dibaca.", e);
        }
    }
    @Override public Anggota tambah(Anggota x) {
        try (Connection c = Database.buka();
             PreparedStatement ps = c.prepareStatement("INSERT INTO anggota (npm, nama) VALUES (?, ?)",
                     Statement.RETURN_GENERATED_KEYS)) {
            isi(ps, x);
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return x.denganId(kunci.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data anggota gagal disimpan.", e);
        }
    }
    @Override public void ubah(Anggota x) {
        try (Connection c = Database.buka();
             PreparedStatement ps = c.prepareStatement("UPDATE anggota SET npm = ?, nama = ? WHERE id = ?")) {
            isi(ps, x);
            ps.setInt(3, x.id());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Data anggota gagal diperbarui.", e);
        }
    }
    @Override public void hapus(int id) {
        try (Connection c = Database.buka();
             PreparedStatement ps = c.prepareStatement("DELETE FROM anggota WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Data anggota gagal dihapus.", e);
        }
    }
    private void isi(PreparedStatement ps, Anggota x) throws SQLException {
        ps.setString(1, x.npm());
        ps.setString(2, x.nama());
    }
    private Anggota baca(ResultSet rs) throws SQLException {
        return new Anggota(rs.getInt("id"), rs.getString("npm"), rs.getString("nama"));
    }
}
