# Jawaban Praktikum PBO 2 Pertemuan 11: Akses Database dengan JDBC

- Nama  : Isnawati
- NPM   : 2410010336
- Kelas : 5C
- Proyek: p11-jdbc-dasar (package `id.ac.uniska.pbo2.p11`)

## 1. Tautan Repository

`https://github.com/<username>/pbo2-2410010336` (isi dengan tautan repository Anda setelah `git push`)

## 2. Tangkapan Layar Keluaran CrudAnggotaKonsol

Jalankan `CrudAnggotaKonsol` di NetBeans (klik kanan file > Run File), lalu tangkap layar jendela Output.
Keluaran yang diharapkan (nomor id dapat berbeda):

```
Daftar anggota:
  2410010001 Siti Rahmah        Teknik Informatika
  2410010002 Budi Santoso       Sistem Informasi
  2410010003 Nur Aisyah         Teknik Informatika
  2410010004 Ahmad Fauzi        Teknik Informatika
  2410020005 Rizky Pratama      Sistem Informasi
  2410020006 Dewi Lestari       Teknik Informatika

Anggota baru disimpan dengan id 7

Hasil pencarian nama "uji":
  2410099999 Anggota Uji        Teknik Informatika   uji@contoh.com

Email diubah, baris terpengaruh: 1

Hasil pencarian nama "uji":
  2410099999 Anggota Uji        Teknik Informatika   uji.baru@contoh.com

Anggota dihapus, baris terpengaruh: 1

Daftar anggota:
  (sama seperti daftar awal, 6 anggota)

Percobaan menghapus anggota 2410010001:
Ditolak MySQL: Cannot delete or update a parent row: a foreign key constraint fails (`pbo2_perpustakaan`.`peminjaman`, CONSTRAINT `fk_peminjaman_anggota` FOREIGN KEY (`anggota_id`) REFERENCES `anggota` (`id`))
```

## 3. Jawaban Eksperimen Praktikum 6

**Eksperimen 1: Laragon di-Stop, lalu jalankan UjiKoneksi.**
Muncul pesan `Koneksi gagal: Communications link failure ...` (driver tidak menerima paket apa pun dari server).
Server MySQL tidak berjalan sehingga koneksi ke `localhost:3306` ditolak. Kesalahan ini berupa `SQLException`, jadi
tertangkap oleh blok `catch (SQLException e)` di `UjiKoneksi` dan program berakhir dengan rapi.

**Eksperimen 2: config.properties diganti nama menjadi config.txt.**
Terjadi `IllegalStateException` dengan pesan "File config.properties tidak ditemukan. Salin config.example.properties
menjadi config.properties." Exception dilempar dari method `bacaKonfigurasi()` di kelas `KoneksiDatabase`
(dipanggil dari `KoneksiDatabase.buka()`, yang dipanggil dari `UjiKoneksi.main`). Karena `UjiKoneksi` hanya menangkap
`SQLException` dan `IllegalStateException` adalah unchecked exception, exception ini tidak tertangkap dan program
berhenti dengan stack trace.

**Eksperimen 3: kode PBO-101 diubah menjadi PBO-001 di CrudBukuKonsol.**
INSERT ditolak dengan `SQLIntegrityConstraintViolationException: Duplicate entry 'PBO-001' for key 'buku.kode'`.
Constraint yang bekerja adalah `UNIQUE` pada kolom `kode` tabel `buku`. Kode PBO-001 sudah dipakai buku
"Core Java Fundamentals", sehingga MySQL menolak kode ganda. Karena exception dilempar dari `tambah`, baris
berikutnya di `main` tidak dijalankan.

**Eksperimen 4: baris `ps.setString(1, "%" + kata + "%")` di cariJudul dihapus.**
Query `... WHERE judul LIKE ?` memiliki satu parameter yang tidak pernah diisi. Saat `executeQuery()` dipanggil,
terjadi `SQLException: No value specified for parameter 1`. Semua parameter `?` wajib diisi sebelum query dijalankan.

## 4. Latihan Mandiri: Menghapus Anggota 2410010001

MySQL menolaknya karena anggota tersebut (Siti Rahmah, id 1) masih dirujuk oleh tabel `peminjaman` melalui
constraint `FOREIGN KEY fk_peminjaman_anggota (anggota_id)`. Ada dua baris peminjaman atas nama anggota itu.
Constraint ini menjaga integritas referensial: tidak boleh ada data peminjaman yang menunjuk ke anggota yang
sudah tidak ada. Anggota baru boleh dihapus (seperti 2410099999) karena belum punya data peminjaman.

## 5. Pertanyaan Refleksi

1. **executeQuery vs executeUpdate.** `executeQuery()` dipakai untuk SELECT dan mengembalikan `ResultSet` yang
   berisi baris hasil. `executeUpdate()` dipakai untuk INSERT, UPDATE, dan DELETE (juga DDL) dan mengembalikan
   `int` berupa jumlah baris yang terpengaruh.

2. **Nomor parameter mulai dari 1 dan tidak mengikuti kolom tabel.** Nomor itu menunjuk urutan tanda tanya (`?`)
   di dalam teks SQL, dihitung dari kiri ke kanan, bukan urutan kolom di tabel. Misalnya pada
   `UPDATE buku SET stok = ? WHERE id = ?`, `?` pertama (stok) adalah parameter 1 dan `?` kedua (id) adalah
   parameter 2. Indeks mulai dari 1 mengikuti konvensi JDBC (berbeda dengan array Java yang mulai dari 0).

3. **Mengapa `admin' --` membuat login tembus.** Input digabung langsung ke teks SQL, sehingga tanda petik
   menutup string username lebih awal dan `-- ` (dua strip diikuti spasi) menjadi awal komentar di MySQL.
   Query menjadi `... WHERE username = 'admin' -- ' AND password_hash = SHA2(...)`. Bagian pemeriksaan kata sandi
   ikut menjadi komentar dan diabaikan, sehingga cukup dengan mengetahui username, login berhasil.
   Pada PreparedStatement, nilai dikirim terpisah dari perintah SQL dan selalu diperlakukan sebagai data,
   sehingga yang dicari adalah username berisi teks `admin' -- ` yang tidak ada, dan login ditolak.

4. **Akibat Connection tidak pernah ditutup.** Setiap koneksi yang terbuka memakai sumber daya (memori, thread,
   slot koneksi) di MySQL. Pada aplikasi yang berjalan lama, koneksi menumpuk sampai mencapai batas
   `max_connections`, lalu MySQL menolak koneksi baru (`Too many connections`) dan aplikasi tidak bisa mengakses
   database lagi. Karena itu koneksi ditutup dengan try-with-resources.

5. **Mengapa kredensial tidak boleh di dalam kode.** Kode ikut di-commit dan diunggah ke GitHub sehingga kata
   sandi dapat dibaca siapa saja yang memiliki akses repository (juga riwayat commit). Selain itu, setiap komputer
   punya konfigurasi berbeda sehingga kode harus diubah setiap pindah lingkungan. Dengan `config.properties`
   yang masuk `.gitignore`, kredensial tetap di komputer masing-masing dan yang diunggah hanya
   `config.example.properties` dengan kata sandi kosong.

## 6. Deklarasi Penggunaan AI

Saya menggunakan Claude (Anthropic) untuk membantu menyusun kerangka proyek Maven, kode program
(`KoneksiDatabase`, `UjiKoneksi`, `CrudBukuKonsol`, `DemoSqlInjection`, `CrudAnggotaKonsol`), dan draf jawaban
eksperimen serta pertanyaan refleksi. Saya telah menjalankan, memeriksa, dan memahami hasilnya sebelum dikumpulkan.

(Sesuaikan kalimat ini dengan penggunaan AI Anda yang sebenarnya.)

## 7. Perintah Git (Praktikum 7)

```
git status
git add .
git commit -m "P11: koneksi JDBC dan CRUD buku dengan PreparedStatement"
git push
```

Pastikan `config.properties` tidak muncul pada hasil `git status`.
