package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Menyimpan buku di List (dipakai sejak Pertemuan 10 dan untuk pengujian). */
public class BukuDaoMemori implements BukuDao {

    private final List<Buku> daftar = new ArrayList<>();
    private int idBerikutnya = 1;

    /** Membuat DAO berisi delapan buku contoh yang sama dengan data di MySQL. */
    public static BukuDaoMemori denganContoh() {
        BukuDaoMemori dao = new BukuDaoMemori();
        dao.tambah(new Buku(0, "BD-001", "Sistem Basis Data", "Abdul Kadir", 2019, 3));
        dao.tambah(new Buku(0, "GIT-001", "Pro Git", "Scott Chacon", 2014, 3));
        dao.tambah(new Buku(0, "HCI-001", "Don't Make Me Think", "Steve Krug", 2014, 1));
        dao.tambah(new Buku(0, "JRK-001", "Jaringan Komputer", "Andrew S. Tanenbaum", 2021, 2));
        dao.tambah(new Buku(0, "PBO-001", "Core Java Fundamentals", "Cay S. Horstmann", 2024, 2));
        dao.tambah(new Buku(0, "PBO-002", "Java How to Program", "Paul Deitel", 2017, 1));
        dao.tambah(new Buku(0, "RPL-001", "UML Distilled", "Martin Fowler", 2003, 2));
        dao.tambah(new Buku(0, "RPL-002", "Clean Code", "Robert C. Martin", 2008, 1));
        return dao;
    }

    @Override
    public List<Buku> semua() {
        List<Buku> hasil = new ArrayList<>(daftar);
        hasil.sort(Comparator.comparing(Buku::kode));
        return hasil;
    }

    @Override
    public List<Buku> cari(String kataKunci) {
        String kunci = kataKunci.toLowerCase();
        return semua().stream()
                .filter(b -> b.kode().toLowerCase().contains(kunci)
                        || b.judul().toLowerCase().contains(kunci)
                        || b.penulis().toLowerCase().contains(kunci))
                .toList();
    }

    @Override
    public Buku cariId(int id) {
        return daftar.stream().filter(b -> b.id() == id).findFirst().orElse(null);
    }

    @Override
    public Buku cariKode(String kode) {
        return daftar.stream().filter(b -> b.kode().equalsIgnoreCase(kode)).findFirst().orElse(null);
    }

    @Override
    public Buku tambah(Buku buku) {
        Buku baru = buku.denganId(idBerikutnya++);
        daftar.add(baru);
        return baru;
    }

    @Override
    public void ubah(Buku buku) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).id() == buku.id()) {
                daftar.set(i, buku);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        daftar.removeIf(b -> b.id() == id);
    }
}
