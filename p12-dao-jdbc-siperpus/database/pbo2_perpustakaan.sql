-- Skrip database Pertemuan 11 (dipakai ulang di Pertemuan 12).
-- Aman dijalankan berulang: tabel dan data yang sudah ada tidak ditimpa.
CREATE DATABASE IF NOT EXISTS pbo2_perpustakaan
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pbo2_perpustakaan;

CREATE TABLE IF NOT EXISTS anggota (
    id   INT AUTO_INCREMENT PRIMARY KEY,
    nim  VARCHAR(15)  NOT NULL UNIQUE,
    nama VARCHAR(100) NOT NULL,
    prodi VARCHAR(60) NOT NULL
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS buku (
    id      INT AUTO_INCREMENT PRIMARY KEY,
    kode    VARCHAR(20)  NOT NULL UNIQUE,
    judul   VARCHAR(150) NOT NULL,
    penulis VARCHAR(100) NOT NULL,
    tahun   SMALLINT     NOT NULL,
    stok    INT          NOT NULL DEFAULT 0,
    CONSTRAINT ck_buku_stok CHECK (stok >= 0)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS peminjaman (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    anggota_id      INT  NOT NULL,
    buku_id         INT  NOT NULL,
    tanggal_pinjam  DATE NOT NULL,
    tanggal_kembali DATE NULL,
    CONSTRAINT fk_pinjam_anggota FOREIGN KEY (anggota_id) REFERENCES anggota (id),
    CONSTRAINT fk_pinjam_buku    FOREIGN KEY (buku_id)    REFERENCES buku (id)
) ENGINE = InnoDB;

INSERT IGNORE INTO anggota (nim, nama, prodi) VALUES
    ('2410010001', 'Anggota Contoh Satu', 'Teknik Informatika'),
    ('2410010002', 'Anggota Contoh Dua',  'Teknik Informatika'),
    ('2410010003', 'Anggota Contoh Tiga', 'Sistem Informasi');

INSERT IGNORE INTO buku (kode, judul, penulis, tahun, stok) VALUES
    ('BD-001',  'Sistem Basis Data',        'Abdul Kadir',          2019, 3),
    ('GIT-001', 'Pro Git',                  'Scott Chacon',         2014, 3),
    ('HCI-001', 'Don''t Make Me Think',     'Steve Krug',           2014, 1),
    ('JRK-001', 'Jaringan Komputer',        'Andrew S. Tanenbaum',  2021, 2),
    ('PBO-001', 'Core Java Fundamentals',   'Cay S. Horstmann',     2024, 2),
    ('PBO-002', 'Java How to Program',      'Paul Deitel',          2017, 1),
    ('RPL-001', 'UML Distilled',            'Martin Fowler',        2003, 2),
    ('RPL-002', 'Clean Code',               'Robert C. Martin',     2008, 1);

-- Riwayat peminjaman contoh: PBO-001 sengaja dipinjam agar penghapusannya ditolak foreign key.
INSERT INTO peminjaman (anggota_id, buku_id, tanggal_pinjam, tanggal_kembali)
SELECT a.id, b.id, '2026-11-20', NULL
FROM anggota a, buku b
WHERE a.nim = '2410010001' AND b.kode = 'PBO-001'
  AND NOT EXISTS (SELECT 1 FROM peminjaman p WHERE p.buku_id = b.id);

INSERT INTO peminjaman (anggota_id, buku_id, tanggal_pinjam, tanggal_kembali)
SELECT a.id, b.id, '2026-11-10', '2026-11-17'
FROM anggota a, buku b
WHERE a.nim = '2410010002' AND b.kode = 'RPL-002'
  AND NOT EXISTS (SELECT 1 FROM peminjaman p WHERE p.buku_id = b.id);
