package id.ac.uniska.pbo2.siperpus.controller;

import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import id.ac.uniska.pbo2.siperpus.util.Validator;
import id.ac.uniska.pbo2.siperpus.view.PanelBuku;

public class BukuController {
    private final BukuDao dao;
    private final PanelBuku view;
    public BukuController(BukuDao dao, PanelBuku view) {
        this.dao = dao;
        this.view = view;
        view.getTambahButton().addActionListener(e -> jalankan(() -> simpan(0)));
        view.getUbahButton().addActionListener(e -> jalankan(() -> {
            if (view.getIdTerpilih() > 0) {
                simpan(view.getIdTerpilih());
            } else {
                view.info("Pilih buku pada tabel terlebih dahulu.");
            }
        }));
        view.getHapusButton().addActionListener(e -> jalankan(() -> {
            if (view.getIdTerpilih() > 0 && view.konfirmasi("Hapus buku terpilih?")) {
                dao.hapus(view.getIdTerpilih());
                muat();
            }
        }));
    }
    public void segarkan() { jalankan(this::muat); }
    private void muat() { view.tampilkan(dao.semua()); }
    private void simpan(int id) {
        if (Validator.kosong(view.getKode()) || Validator.kosong(view.getJudul())
                || !Validator.stokValid(view.getStok())) {
            view.info("Kode dan judul wajib diisi, stok berupa angka 0 sampai 999.");
            return;
        }
        Buku buku = new Buku(id, view.getKode(), view.getJudul(), view.getPengarang(),
                Integer.parseInt(view.getStok()));
        if (id == 0) {
            dao.tambah(buku);
        } else {
            dao.ubah(buku);
        }
        muat();
        view.bersihkan();
        view.info("Data buku tersimpan.");
    }
    private void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (DataAksesException e) {
            view.info(e.getMessage() + " " + e.getCause().getMessage());
        }
    }
}
