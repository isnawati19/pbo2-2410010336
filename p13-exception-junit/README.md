# p13-exception-junit

Praktikum PBO 2 Pertemuan 13: Exception Handling dan Unit Test (JUnit 5).

## Membuka di NetBeans
1. Ekstrak zip.
2. File > Open Project, pilih folder `p13-exception-junit`.
3. Klik kanan proyek > Build (Maven mengunduh JUnit saat pertama kali, perlu internet).
4. Klik kanan proyek > Test. Hasil yang benar: 33 test lulus, BUILD SUCCESS.
5. Demo: klik kanan `DemoPeminjaman.java` > Run File.

## Isi
- `model`, `dao`, `dao/memori`: model Buku, Anggota, Peminjaman dan DAO di memori
- `service`: `AturanPeminjamanException` (checked) dan `PeminjamanService` (pinjam, kembalikan, perpanjang, hitungDenda)
- `util/Validator`: validasi isian form
- `src/test`: `ValidatorTest` (17), `PeminjamanServiceTest` (12), `PerpanjanganTest` (4)
- `CATATAN_P13.md`: catatan eksperimen, jawaban refleksi, deklarasi AI
