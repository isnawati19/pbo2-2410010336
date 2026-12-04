# Jawaban Eksperimen Praktikum 6: P10 Class Diagram dan MVC

Nama: Isnawati | NIM: 2410010336 | Kelas: 5C

## Eksperimen 1: `BukuDaoMemori.denganContoh()` diganti `new BukuDaoMemori()`

**Yang tampil:** jendela terbuka dengan tabel kosong dan status "Menampilkan 0 buku". Tombol Ubah dan Hapus nonaktif karena tidak ada baris yang dipilih. Buku harus ditambahkan sendiri lewat tombol Tambah.

**Kelas yang diubah:** hanya `AplikasiBuku`, satu baris pada method `main`. `BukuController`, `PanelBuku`, dan `BukuDao` tidak perlu diubah karena controller hanya bergantung pada interface `BukuDao`, tidak pada cara DAO diisi.

## Eksperimen 2: menambah buku berkode `PBO-001`

Kode `PBO-001` sudah lulus validasi format di `DialogBuku`, sehingga dialog tertutup dan mengembalikan objek `Buku` ke controller. Controller memanggil `dao.cariKode(...)` dan menemukan kode yang sudah dipakai, lalu `view.tampilkanKesalahan` menampilkan pesan "Kode PBO-001 sudah dipakai buku lain."

Setelah pesan ditutup, dialog **muncul kembali dengan isian sebelumnya** (kode, judul, penulis, tahun, dan stok masih terisi), karena controller memanggil `tampilkanDialog("Tambah Buku", isian)` dengan buku isian terakhir sebagai nilai awal. Pengguna tinggal mengganti kode tanpa mengetik ulang semuanya.

## Eksperimen 3: memindahkan `dao.hapus` ke dalam `PanelBuku`

`PanelBuku` sekarang harus mengimpor `id.ac.uniska.pbo2.siperpus.dao.BukuDao` dan memiliki atribut/akses ke objek DAO (dan untuk membuatnya, bisa juga harus mengenal `BukuDaoMemori`).

**Mengapa melanggar MVC:** aturan praktisnya adalah view tidak memanggil DAO secara langsung. Dengan perubahan ini view ikut mengurus data dan cara penyimpanannya, padahal tugas view hanya menyusun komponen dan menampilkan data. Akibatnya:

- controller tidak lagi menjadi penghubung satu-satunya, sehingga alur "aksi, model, pembaruan view" terpecah;
- `PanelBuku` jadi terikat pada lapisan data sehingga sulit dipakai ulang dan diuji tanpa DAO;
- saat penyimpanan diganti (misalnya ke database) kelas tampilan ikut harus diperiksa dan diubah.

## Eksperimen 4: menambah `List<Buku> stokHabis();` pada `BukuDao`

Kelas yang langsung gagal dikompilasi adalah **`BukuDaoMemori`**, dengan pesan kira-kira "BukuDaoMemori is not abstract and does not override abstract method stokHabis() in BukuDao".

**Alasannya:** method di interface bersifat abstract. Kelas konkret yang `implements BukuDao` wajib mengimplementasikan semua method-nya (kontrak). `BukuController`, `PanelBuku`, dan `AplikasiBuku` tetap bisa dikompilasi karena hanya memakai method yang sudah ada. Nanti `BukuDaoJdbc` (Pertemuan 12) juga harus menambahkan method ini.

## Eksperimen 5: menambah tombol Cetak di `PanelBuku` tanpa event

Kelas yang perlu diubah agar tombol itu melakukan sesuatu adalah **`BukuController`**: controller memasang listener pada tombol Cetak (dan memanggil model/DAO untuk mengambil data yang akan dicetak). Di `PanelBuku` hanya perlu ditambahkan getter, misalnya `getCetakButton()`, supaya controller bisa mengakses tombolnya, sama seperti tombol Tambah, Ubah, dan Hapus.

**Mengapa bukan `PanelBuku`:** `PanelBuku` adalah view, tugasnya hanya menyusun komponen dan menampilkan data. Menanggapi aksi pengguna, mengambil data, dan memutuskan apa yang dilakukan adalah tanggung jawab controller.

---

## Pertanyaan Refleksi (Bagian G)

1. **Inheritance vs realization:** inheritance (pewarisan antarkelas, mis. `Buku` dan `Majalah` ke `Koleksi`) memakai garis utuh berkepala segitiga kosong. Realization (kelas mengimplementasikan interface, mis. `BukuDaoMemori` ke `BukuDao`) memakai garis putus-putus berkepala segitiga kosong.
2. **Atribut `dao` bertipe `BukuDao`:** agar controller hanya bergantung pada kontrak, bukan implementasi. Penyimpanan bisa diganti (memori ke JDBC) tanpa mengubah controller dan tampilan.
3. **Yang tidak boleh ada di view:** akses atau logika data (memanggil DAO, menyimpan/menghapus data) dan logika alur aplikasi. View hanya menyusun komponen dan menampilkan data.
4. *(Bergantung pada topik kelompok; diisi bersama kelompok.)*
5. **Jika penyimpanan diganti MySQL:** cukup menambah kelas implementasi baru (mis. `BukuDaoJdbc`) dan mengganti pembuatan DAO di `AplikasiBuku`. `BukuController`, `PanelBuku`, `DialogBuku`, dan `Buku` tidak berubah.
