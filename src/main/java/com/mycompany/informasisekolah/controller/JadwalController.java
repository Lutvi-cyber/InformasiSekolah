package com.mycompany.informasisekolah.controller;

import com.mycompany.informasisekolah.model.Jadwal;
import com.mycompany.informasisekolah.model.Sekolah;
import com.mycompany.informasisekolah.view.JadwalView;
import com.mycompany.informasisekolah.view.Notifikasi;
import javafx.collections.FXCollections;

/** Menghubungkan JadwalView dengan model. */
public class JadwalController {
    private static final String SEMUA = "Semua hari";
    private static final String[] HARI = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
    private final Sekolah sekolah;
    private final JadwalView view;
    private final Aksi aksi;

    /**
     * @param sekolah model
     * @param view tampilan
     * @param aksi pelaksana perubahan
     */
    public JadwalController(Sekolah sekolah, JadwalView view, Aksi aksi) {
        this.sekolah = sekolah; this.view = view; this.aksi = aksi;
        view.hari.getItems().setAll(HARI);
        view.hari.setValue(HARI[0]);
        view.filter.getItems().add(SEMUA);
        view.filter.getItems().addAll(HARI);
        view.filter.setValue(SEMUA);
        view.filter.setOnAction(e -> segarkan());
        view.tambah.setOnAction(e -> tambah());
        view.hapus.setOnAction(e -> hapus());
        segarkan();
    }
    /** Menampilkan ulang jadwal dan daftar guru terbaru. */
    public void segarkan() {
        String hari = view.filter.getValue();
        view.guru.getItems().setAll(sekolah.getNamaGuru());
        view.tabel.setItems(FXCollections.observableArrayList(sekolah.getDaftarJadwal())
                .filtered(j -> SEMUA.equals(hari) || j.getHari().equals(hari)));
        view.tabel.refresh();
    }
    private void tambah() {
        boolean berhasil = aksi.jalankan(view, () -> sekolah.tambahJadwal(view.hari.getValue(),
                view.jam.getText(), view.mapel.getText(), view.kelas.getText(), view.guru.getValue()),
                "Jadwal ditambahkan.");
        if (!berhasil) return;
        view.jam.clear();
        view.mapel.clear();
        view.kelas.clear();
        segarkan();
    }
    private void hapus() {
        Jadwal pilihan = view.tabel.getSelectionModel().getSelectedItem();
        if (pilihan == null) {
            Notifikasi.galat("Pilih satu jadwal dulu.");
        } else if (Notifikasi.konfirmasi("Hapus jadwal " + pilihan.getMapel() + "?")
                && aksi.jalankan(view, () -> sekolah.getDaftarJadwal().remove(pilihan), "Jadwal dihapus.")) {
            segarkan();
        }
    }
}
