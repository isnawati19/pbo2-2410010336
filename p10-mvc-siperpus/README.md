# P10: SiPerpus dengan Pola MVC dan DAO di Memori

Praktikum PBO 2 (TIF1508) Pertemuan 10: Class Diagram dan Struktur Proyek MVC.

- Nama: Isnawati
- NIM: 2410010336
- Kelas: 5C

## Struktur Paket (`id.ac.uniska.pbo2.siperpus`)

| Paket | Isi | Peran |
|---|---|---|
| `model` | `Buku` | Data |
| `dao` | `BukuDao` | Kontrak akses data |
| `dao.memori` | `BukuDaoMemori` | Penyimpanan di memori beserta data contoh |
| `view` | `PanelBuku`, `DialogBuku`, `JendelaBuku` (.java dan .form), `BukuTableModel` | Tampilan Swing |
| `controller` | `BukuController` | Penghubung view dan DAO |
| (akar) | `AplikasiBuku` | Merakit model, view, dan controller |

## Cara Menjalankan

1. Buka folder `p10-mvc-siperpus` di Apache NetBeans (File, Open Project).
2. Klik kanan proyek, pilih **Clean and Build** (mengunduh FlatLaf 3.5.4 lewat Maven).
3. Jalankan `AplikasiBuku.java` (klik kanan, Run File), atau Run Project.

Persyaratan: JDK 21 atau lebih baru.

Berkas jawaban: `JAWABAN_EKSPERIMEN_P10.md` dan `DEKLARASI_AI.md`.
