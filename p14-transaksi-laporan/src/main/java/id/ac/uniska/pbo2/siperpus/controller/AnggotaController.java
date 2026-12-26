package id.ac.uniska.pbo2.siperpus.controller;

import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.util.Validator;
import id.ac.uniska.pbo2.siperpus.view.PanelAnggota;

public class AnggotaController {
    private final AnggotaDao dao;
    private final PanelAnggota view;
    public AnggotaController(AnggotaDao dao, PanelAnggota view) {
        this.dao = dao;
        this.view = view;
        view.getTambahButton().addActionListener(e -> jalankan(() -> simpan(0)));
        view.getUbahButton().addActionListener(e -> jalankan(() -> {
            if (view.getIdTerpilih() > 0) {
                simpan(view.getIdTerpilih());
            } else {
                view.info("Pilih anggota pada tabel terlebih dahulu.");
            }
        }));
        view.getHapusButton().addActionListener(e -> jalankan(() -> {
            if (view.getIdTerpilih() > 0 && view.konfirmasi("Hapus anggota terpilih?")) {
                dao.hapus(view.getIdTerpilih());
                muat();
            }
        }));
    }
    public void segarkan() { jalankan(this::muat); }
    private void muat() { view.tampilkan(dao.semua()); }
    private void simpan(int id) {
        if (!Validator.npmValid(view.getNpm()) || Validator.kosong(view.getNama())) {
            view.info("NPM harus 10 digit dan nama wajib diisi.");
            return;
        }
        Anggota a = new Anggota(id, view.getNpm(), view.getNama());
        if (id == 0) {
            dao.tambah(a);
        } else {
            dao.ubah(a);
        }
        muat();
        view.bersihkan();
        view.info("Data anggota tersimpan.");
    }
    private void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (DataAksesException e) {
            view.info(e.getMessage() + " " + e.getCause().getMessage());
        }
    }
}
