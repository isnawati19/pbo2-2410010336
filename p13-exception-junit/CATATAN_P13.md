# Catatan Praktikum PBO 2 Pertemuan 13: Exception Handling dan Unit Test

Nama : Isnawati
NIM  : 2410010336
Kelas: 5C
Proyek: `p13-exception-junit` (package `id.ac.uniska.pbo2.siperpus`)

## 1. Hasil pengujian

| Kelompok test | Jumlah | Hasil |
|---|---|---|
| `ValidatorTest` | 17 | lulus |
| `PeminjamanServiceTest` | 12 | lulus |
| `PerpanjanganTest` (latihan mandiri) | 4 | lulus |
| **Total** | **33** | **BUILD SUCCESS, 0 gagal** |

Method `perpanjang` ditulis di `PeminjamanService` tanpa mengubah file `PerpanjanganTest.java`.
Urutan pemeriksaan: data ada, belum dikembalikan, belum pernah diperpanjang, belum lewat jatuh tempo.
Perpanjangan yang sudah pernah dilakukan dikenali dari selisih tanggal pinjam dan jatuh tempo lebih dari 7 hari (sesuai petunjuk modul).

## 2. Catatan eksperimen Praktikum 6

Setiap eksperimen dijalankan satu per satu, lalu kode dikembalikan seperti semula.

| No | Perubahan | Test yang gagal | Pesan kegagalan | Arti kegagalan |
|---|---|---|---|---|
| 1 | `DENDA_PER_HARI` menjadi 2000 | 3 test: `kembaliTerlambatDikenaiDenda` (denda 3 hari), `hitungDendaSesuaiHariTerlambat` untuk 1 hari dan 5 hari | `expected: <3000> but was: <6000>`, `expected: <1000> but was: <2000>`, `expected: <5000> but was: <10000>` | Tarif denda adalah aturan bisnis. Test mengunci tarif Rp1.000 per hari, sehingga perubahan tarif yang tidak disengaja langsung ketahuan. Test dengan denda 0 tetap lulus karena 0 x 2000 = 0. |
| 2 | Hapus `Math.max(0, ...)` pada `hitungDenda` | 1 test: `hitungDendaSesuaiHariTerlambat` untuk -2 hari | `expected: <0> but was: <-2000>` | Buku yang dikembalikan lebih awal dari jatuh tempo menghasilkan selisih hari negatif. Tanpa `Math.max`, denda menjadi negatif (perpustakaan membayar anggota). Test batas bawah menangkap bug ini. |
| 3 | Pemeriksaan `sudahKembali()` di `kembalikan` dijadikan komentar | 1 test: `kembalikanDuaKaliDitolak` | `Expected AturanPeminjamanException to be thrown, but nothing was thrown` | Pengembalian kedua tidak lagi ditolak, sehingga stok buku bisa bertambah dua kali untuk satu peminjaman. Test ini melindungi konsistensi stok. |
| 4 | Hapus `@BeforeEach` pada `PeminjamanServiceTest` | 8 test (semua test non-parameterized di kelas itu) | `NullPointerException: Cannot invoke "...BukuDaoMemori.tambah(...)" because "this.bukuDao" is null` dan sejenisnya | Tanpa `@BeforeEach`, field `bukuDao`, `service`, `buku`, dan `anggota` tidak pernah diisi. 4 test `hitungDenda` tetap lulus karena memakai method `static` yang tidak butuh data. Ini menunjukkan fungsi `@BeforeEach`: menyiapkan data yang sama untuk setiap test. |

## 3. Jawaban pertanyaan refleksi

1. **Mengapa `AturanPeminjamanException` checked, sedangkan `DataAksesException` unchecked?**
   Stok habis, batas pinjam tercapai, atau buku sudah dikembalikan adalah kondisi wajar yang bisa dipulihkan. Pemanggil (misalnya form) harus memikirkannya dan memberi tahu pengguna, jadi kompiler memaksa penanganan lewat checked exception. Kegagalan database (koneksi putus, SQL salah) jarang bisa diperbaiki di setiap tempat pemanggilan. Jika dibuat checked, semua method di tengah harus menulis `throws` atau `try-catch` yang tidak berguna. Dengan unchecked, exception cukup ditangani sekali di lapisan paling atas.

2. **Apa perbedaan pesan untuk pengguna dan catatan log untuk programmer?**
   Pesan pengguna ditulis dengan bahasa yang mudah dipahami dan memberi tahu apa yang harus dilakukan, misalnya "Stok buku Clean Code sedang habis." Catatan log ditujukan untuk programmer dan memuat detail teknis seperti nama kelas, nomor baris, stack trace, serta nilai parameter, dengan level (SEVERE, WARNING, INFO, FINE) agar mudah disaring. Detail teknis tidak ditampilkan ke pengguna karena membingungkan dan bisa membocorkan struktur aplikasi.

3. **Mengapa unit test service tidak memakai MySQL?**
   Service hanya berisi aturan bisnis dan tidak perlu tahu cara data disimpan. Dengan DAO di memori, test berjalan sangat cepat, tidak butuh server dan konfigurasi, selalu mulai dari data bersih sehingga hasilnya konsisten, dan kegagalan test pasti berasal dari logika service, bukan dari koneksi atau data database.

4. **Test mana yang gagal pada eksperimen nomor 2, dan apa artinya?**
   Test yang gagal adalah `hitungDendaSesuaiHariTerlambat` untuk kasus -2 hari (`expected: <0> but was: <-2000>`). Artinya pengembalian lebih cepat dari jatuh tempo menghasilkan denda negatif. Perilaku yang benar adalah denda 0, dan `Math.max(0, ...)` yang menjamin hal itu.

5. **Apa manfaat menulis test lebih dahulu seperti pada latihan perpanjangan?**
   Test menjadi spesifikasi yang jelas dan dapat dijalankan: kita tahu kapan pekerjaan selesai (semua test lulus). Kode yang ditulis hanya sebatas yang dibutuhkan, desain method (nama, parameter, exception) dipikirkan dari sisi pemakai lebih dulu, dan setiap perubahan berikutnya aman karena ada jaring pengaman terhadap regresi.

## 4. Git

```
git add .
git commit -m "P13: aturan peminjaman, custom exception, dan unit test"
git commit -m "P13: tambah method perpanjang sampai 33 test lulus"
git push
```

Tautan repository: `https://github.com/<username>/pbo2-2410010336` (isi dengan tautan repository Anda).

## 5. Deklarasi penggunaan AI

Saya menggunakan Claude (Anthropic) untuk membantu menyusun proyek NetBeans, menulis method `perpanjang`, menjalankan test dan eksperimen, serta merapikan catatan ini. Kode dan hasil sudah saya periksa dan saya pahami sebelum dikumpulkan.
