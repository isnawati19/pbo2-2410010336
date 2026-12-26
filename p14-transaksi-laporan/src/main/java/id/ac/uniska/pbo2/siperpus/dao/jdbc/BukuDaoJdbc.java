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
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.model.Buku;

public class BukuDaoJdbc implements BukuDao {
    @Override public List<Buku> semua() {
        try (Connection c = Database.buka();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM buku ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            List<Buku> hasil = new ArrayList<>();
            while (rs.next()) {
                hasil.add(baca(rs));
            }
            return hasil;
        } catch (SQLException e) {
            throw new DataAksesException("Data buku gagal dibaca.", e);
        }
    }
    @Override public Buku cariId(int id) {
        try (Connection c = Database.buka();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM buku WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? baca(rs) : null;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data buku gagal dibaca.", e);
        }
    }
    @Override public Buku tambah(Buku x) {
        try (Connection c = Database.buka();
             PreparedStatement ps = c.prepareStatement("INSERT INTO buku (kode, judul, pengarang, stok) VALUES (?, ?, ?, ?)",
                     Statement.RETURN_GENERATED_KEYS)) {
            isi(ps, x);
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return x.denganId(kunci.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data buku gagal disimpan.", e);
        }
    }
    @Override public void ubah(Buku x) {
        try (Connection c = Database.buka();
             PreparedStatement ps = c.prepareStatement("UPDATE buku SET kode = ?, judul = ?, pengarang = ?, stok = ? WHERE id = ?")) {
            isi(ps, x);
            ps.setInt(5, x.id());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Data buku gagal diperbarui.", e);
        }
    }
    @Override public void hapus(int id) {
        try (Connection c = Database.buka();
             PreparedStatement ps = c.prepareStatement("DELETE FROM buku WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Data buku gagal dihapus.", e);
        }
    }
    private void isi(PreparedStatement ps, Buku x) throws SQLException {
        ps.setString(1, x.kode());
        ps.setString(2, x.judul());
        ps.setString(3, x.pengarang());
        ps.setInt(4, x.stok());
    }
    private Buku baca(ResultSet rs) throws SQLException {
        return new Buku(rs.getInt("id"), rs.getString("kode"), rs.getString("judul"), rs.getString("pengarang"), rs.getInt("stok"));
    }
}
