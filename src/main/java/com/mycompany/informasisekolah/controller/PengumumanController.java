package com.mycompany.informasisekolah.controller;

import com.mycompany.informasisekolah.model.Pengumuman;
import com.mycompany.informasisekolah.model.Sekolah;
import com.mycompany.informasisekolah.view.Notifikasi;
import com.mycompany.informasisekolah.view.PengumumanView;
import java.time.LocalDate;

/** Menghubungkan PengumumanView dengan model. */
public class PengumumanController {
    private final Sekolah sekolah;
    private final PengumumanView view;
    private final Aksi aksi;

    /**
     * @param sekolah model
     * @param view tampilan
     * @param aksi pelaksana perubahan
     */
    public PengumumanController(Sekolah sekolah, PengumumanView view, Aksi aksi) {
        this.sekolah = sekolah; this.view = view; this.aksi = aksi;
        view.terbitkan.setOnAction(e -> terbitkan());
        view.hapus.setOnAction(e -> hapus());
        view.tabel.getSelectionModel().selectedItemProperty().addListener(
                (o, lama, baru) -> view.baca.setText(baru == null ? "" : baru.getIsi()));
        segarkan();
    }
    /** Menampilkan ulang daftar pengumuman. */
    public void segarkan() { view.tabel.getItems().setAll(sekolah.getDaftarPengumuman()); }

    private void terbitkan() {
        boolean berhasil = aksi.jalankan(view, () -> sekolah.tambahPengumuman(view.judul.getText(),
                view.isi.getText(), LocalDate.now()), "Pengumuman diterbitkan.");
        if (!berhasil) return;
        view.judul.clear();
        view.isi.clear();
        segarkan();
    }
    private void hapus() {
        Pengumuman pilihan = view.tabel.getSelectionModel().getSelectedItem();
        if (pilihan == null) {
            Notifikasi.galat("Pilih satu pengumuman dulu.");
        } else if (Notifikasi.konfirmasi("Hapus pengumuman ini?")
                && aksi.jalankan(view, () -> sekolah.getDaftarPengumuman().remove(pilihan), "Pengumuman dihapus.")) {
            segarkan();
        }
    }
}
