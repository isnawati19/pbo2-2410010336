# Jawaban Praktikum PBO 2 – Pertemuan 12
Integrasi GUI dan Database dengan DAO — proyek `p12-dao-jdbc-siperpus`

## Cara menjalankan
1. Aktifkan MySQL di Laragon, lalu jalankan `database/pbo2_perpustakaan.sql` di HeidiSQL (aman dijalankan ulang).
2. Salin `config.example.properties` menjadi `config.properties` (sudah disediakan; sesuaikan user/sandi bila perlu).
3. Buka folder proyek di NetBeans (File > Open Project), klik kanan proyek > Run, atau jalankan `AplikasiBuku`.

## Jawaban Eksperimen Praktikum 6
1. **Tambah buku, tutup, jalankan lagi.** Buku tetap ada karena tersimpan di tabel `buku` MySQL. Pada Pertemuan 10 (`BukuDaoMemori`) data hanya ada di `List` dalam memori sehingga hilang begitu aplikasi ditutup dan kembali ke 8 buku contoh.
2. **Hapus PBO-001 ditolak.** Buku PBO-001 sudah tercatat di tabel `peminjaman`, dan tabel itu memiliki foreign key ke `buku`. MySQL menolak `DELETE` dan melempar `SQLIntegrityConstraintViolationException`. Pesan *"Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman."* berasal dari blok `catch` di `BukuDaoJdbc.hapus()`, dibungkus menjadi `DataAksesException`, lalu ditampilkan controller melalui `jalankan()`.
3. **MySQL dihentikan lalu klik Cari.** Muncul dialog kesalahan: *"Data buku gagal dibaca."* beserta baris *Detail* berisi penyebab dari driver (Communications link failure). Aplikasi tidak berhenti karena `DataAksesException` ditangkap controller. Setelah MySQL dijalankan lagi, Cari berfungsi normal.
4. **UPDATE judul di HeidiSQL lalu klik Cari.** Tabel langsung berubah karena setiap `muatData()` menjalankan `SELECT` baru lewat koneksi baru ke database. Tidak ada cache di aplikasi, sehingga data yang tampil selalu data terbaru di MySQL.
5. **Kembali ke `BukuDaoMemori.denganContoh()`.** Aplikasi tetap berjalan walau MySQL mati, karena data tidak memakai database sama sekali. Ini menunjukkan view dan controller tidak bergantung pada implementasi DAO.

## Jawaban Pertanyaan Refleksi
1. `BukuController` dan view hanya mengenal interface `BukuDao`. Implementasi dipilih di satu tempat, yaitu baris `new BukuDaoJdbc()` di `AplikasiBuku`, sehingga cukup satu baris diganti untuk berpindah penyimpanan.
2. Interface DAO tidak perlu `throws SQLException` sehingga tidak bergantung pada JDBC; controller menangani kegagalan di satu tempat; pesan dapat dibuat ramah pengguna dengan penyebab asli tetap tersimpan (`getCause()`); dan implementasi lain (memori, file) memakai kontrak yang sama.
3. Pemeriksaan di controller memberi pesan jelas dan membuka dialog lagi dengan isian sebelumnya, tanpa menunggu `SQLException` dari constraint. Constraint `UNIQUE` tetap berguna sebagai pengaman terakhir (misalnya dua pengguna menambah kode yang sama bersamaan).
4. `BukuDaoJdbc` (SQL dan pemetaan `keBuku`), serta kelas yang bergantung pada kolom seperti model `Buku` bila kolom bertambah. View dan controller tidak berubah kecuali menampilkan kolom baru.
5. Contoh pembagian untuk kelompok: anggota A mengerjakan DAO dan skrip database tabel master pertama, anggota B DAO tabel kedua, anggota C view (panel dan dialog), anggota D controller dan integrasi, dengan setiap anggota memiliki commit pada fitur CRUD. Sesuaikan dengan kelompok Anda.

## Struktur proyek (perubahan dari Pertemuan 10)
- Baru: `config/Database.java`, `dao/DataAksesException.java`, `dao/jdbc/BukuDaoJdbc.java`
- Diubah: `controller/BukuController.java` (setiap aksi dibungkus `jalankan()`), `AplikasiBuku.java` (memakai `BukuDaoJdbc`)
- Tidak berubah: `Buku`, `BukuDao`, `PanelBuku`, `DialogBuku`, `JendelaBuku`, `BukuTableModel`
- Tambahan: `database/pbo2_perpustakaan.sql`, `config.example.properties`, `.gitignore` (mencantumkan `config.properties`)

## Perintah Git (Praktikum 7)
```
git status
git add .
git commit -m "P12: data buku tersimpan di MySQL melalui BukuDaoJdbc"
git push
```

## Deklarasi penggunaan AI
Isi sesuai kenyataan, contoh: "Menggunakan Claude (Anthropic) untuk membantu menyusun kode proyek dan draf jawaban eksperimen; seluruh hasil sudah dijalankan dan dipahami sendiri."
