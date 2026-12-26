package id.ac.uniska.pbo2.siperpus.model;

import java.time.LocalDate;

public record Peminjaman(int id, int anggotaId, int bukuId, LocalDate tanggalPinjam,
        LocalDate jatuhTempo, LocalDate tanggalKembali, long denda) {
    public Peminjaman denganId(int baru) {
        return new Peminjaman(baru, anggotaId, bukuId, tanggalPinjam, jatuhTempo, tanggalKembali, denda);
    }
    public Peminjaman dikembalikan(LocalDate tanggal, long nilai) {
        return new Peminjaman(id, anggotaId, bukuId, tanggalPinjam, jatuhTempo, tanggal, nilai);
    }
}
