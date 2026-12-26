# Jawaban P14
Jawaban eksperimen berdasarkan cara kerja kode; coba sendiri dan sertakan tangkapan layar.

## Eksperimen Praktikum 6
1. `= NULL`: tabel "Buku yang belum dikembalikan" kosong tanpa pesan error, karena perbandingan dengan
   NULL tidak pernah bernilai benar. Harus memakai `IS NULL`.
2. Pinjaman keempat ditolak: "Anggota sudah meminjam 3 buku." Pesan berasal dari PeminjamanService
   (AturanPeminjamanException); controller hanya meneruskannya ke view.
3. Service menambah stok di database saat pengembalian. Ketika tab Buku dibuka, event stateChanged
   memanggil BukuController.segarkan() sehingga data dibaca ulang.

## Eksperimen Tugas 2
1. Status Terlambat dibandingkan dengan tanggal hari ini (jatuh_tempo < acuan) dan hanya untuk buku yang
   belum kembali, jadi hasil berubah mengikuti hari dan pengembalian.
2. Bisa. Denda diekspor sebagai angka polos (3000), bukan "Rp3.000", sehingga SUM berfungsi.
3. Hasil yang diharapkan: judul "SiPerpus, Daftar Peminjaman 01/09/2026 sampai 30/09/2026" dan
   "Halaman 1" di bagian bawah.

## Refleksi
1. Tabel peminjaman hanya menyimpan id; NPM, nama, kode, dan judul ada di tabel lain, sehingga perlu JOIN.
2. Agar bisa dijumlahkan, diurutkan, dan diekspor sebagai angka. Format "Rp" cukup urusan renderer.
3. Hasil uji menjadi bias: kesulitan menemukan tombol tidak terdeteksi.
4. (Isi sesuai hasil uji kegunaan kelompok Anda.)
5. Agar keduanya berhasil atau dibatalkan bersama. Jika stok gagal diperbarui setelah peminjaman tersimpan,
   data tidak konsisten. Proyek ini mengikuti modul dan belum memakai commit/rollback.

## Uji kegunaan (diisi setelah diuji ke minimal 3 peserta)
Skenario: (1) daftarkan Rina Wati, NPM 2410010099; (2) Rina meminjam Clean Code hari ini, sebutkan jatuh
temponya; (3) Nur Aisyah mengembalikan buku hari ini, sebutkan dendanya; (4) simpan daftar peminjaman
September 2026 untuk dibuka di Excel.

| Peserta | Skenario | Berhasil? | Waktu | Kesalahan / ucapan |
|---|---|---|---|---|
| | | | | |

| Temuan | Bukti | Heuristik Nielsen | Keparahan 0-4 | Perbaikan |
|---|---|---|---|---|
| | | | | |

## Deklarasi penggunaan AI
Saya memakai Claude (Anthropic) untuk membantu membuat kode proyek dan draf jawaban.
