-- PERHATIAN: menghapus dan membuat ulang database pbo2_perpustakaan
DROP DATABASE IF EXISTS pbo2_perpustakaan;
CREATE DATABASE pbo2_perpustakaan CHARACTER SET utf8mb4;
USE pbo2_perpustakaan;
CREATE TABLE buku (id INT AUTO_INCREMENT PRIMARY KEY, kode VARCHAR(10) NOT NULL UNIQUE,
  judul VARCHAR(150) NOT NULL, pengarang VARCHAR(100) NOT NULL DEFAULT '', stok INT NOT NULL DEFAULT 0);
CREATE TABLE anggota (id INT AUTO_INCREMENT PRIMARY KEY, npm CHAR(10) NOT NULL UNIQUE, nama VARCHAR(100) NOT NULL);
CREATE TABLE peminjaman (id INT AUTO_INCREMENT PRIMARY KEY, anggota_id INT NOT NULL, buku_id INT NOT NULL,
  tanggal_pinjam DATE NOT NULL, jatuh_tempo DATE NOT NULL, tanggal_kembali DATE NULL, denda BIGINT NOT NULL DEFAULT 0,
  FOREIGN KEY (anggota_id) REFERENCES anggota(id), FOREIGN KEY (buku_id) REFERENCES buku(id));
INSERT INTO buku (kode, judul, pengarang, stok) VALUES
 ('PBO-001','Core Java Fundamentals','Cay S. Horstmann',4),('RPL-001','UML Distilled','Martin Fowler',3),
 ('HCI-001','Don''t Make Me Think','Steve Krug',2),('GIT-001','Pro Git','Scott Chacon',3),
 ('PBO-002','Java How to Program','Paul Deitel',2),('BD-001','Sistem Basis Data','Fathansyah',3),
 ('RPL-002','Clean Code','Robert C. Martin',3);
INSERT INTO anggota (npm, nama) VALUES ('2410010001','Siti Rahmah'),('2410010002','Budi Santoso'),
 ('2410010003','Nur Aisyah'),('2410010004','Ahmad Fauzi'),('2410020005','Rizky Pratama'),('2410020006','Dewi Lestari');
INSERT INTO peminjaman (anggota_id, buku_id, tanggal_pinjam, jatuh_tempo, tanggal_kembali, denda) VALUES
 (1,1,'2026-09-01','2026-09-08','2026-09-07',0),(2,2,'2026-09-02','2026-09-09','2026-09-12',3000),
 (3,1,'2026-09-05','2026-09-12',NULL,0),(4,3,'2026-09-11','2026-09-18',NULL,0),
 (1,4,'2026-09-14','2026-09-21','2026-09-20',0),(5,5,'2026-09-15','2026-09-22',NULL,0),
 (6,1,'2026-09-20','2026-09-27','2026-09-30',3000),(2,6,'2026-09-25','2026-10-02',NULL,0);
