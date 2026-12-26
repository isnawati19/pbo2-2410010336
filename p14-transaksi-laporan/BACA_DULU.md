# p14-transaksi-laporan

## Menjalankan
1. Laragon: Start All, lalu jalankan `database/pbo2_perpustakaan.sql` (HeidiSQL > File > Run SQL file).
   Script ini MENGHAPUS database pbo2_perpustakaan yang lama; cadangkan bila perlu.
2. NetBeans: File > Open Project > pilih folder p14-transaksi-laporan.
3. Klik kanan proyek > Build with Dependencies (perlu internet pertama kali), lalu Run.
4. Klik kanan proyek > Test.

Login database: root tanpa sandi (ubah di config/Database.java bila berbeda).

## Catatan penting
- Kode proyek P12/P13 dan folder kode P14 dari dosen tidak tersedia, jadi kelas yang tidak ada di modul
  ditulis ulang (termasuk tabel database, PanelBuku, PanelAnggota, dan semua test kecuali EksporCsvTest).
- Proyek ini punya 16 test, bukan 39. Untuk bukti "39 test lulus", salin Test Packages P13 dan
  FormatTest dosen; nama method/konstruktor mungkin perlu disesuaikan.
- Anggota dan Buku dikelola langsung di panel (tanpa DialogAnggota).
- Denda Rp1.000/hari, lama pinjam 7 hari, maksimal 3 buku (disesuaikan dengan data pada gambar modul
  dan eksperimen; cocokkan dengan aturan P13 Anda).
