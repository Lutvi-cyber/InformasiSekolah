package com.mycompany.informasisekolah.controller;

import com.mycompany.informasisekolah.model.Orang;
import com.mycompany.informasisekolah.model.Peran;
import com.mycompany.informasisekolah.model.Sekolah;
import com.mycompany.informasisekolah.view.Notifikasi;
import com.mycompany.informasisekolah.view.OrangView;
import javafx.collections.FXCollections;

/** Menghubungkan OrangView dengan model. */
public class OrangController {
    private final Sekolah sekolah;
    private final OrangView view;
    private final Aksi aksi;

    /**
     * @param sekolah model
     * @param view tampilan
     * @param aksi pelaksana perubahan
     */
    public OrangController(Sekolah sekolah, OrangView view, Aksi aksi) {
        this.sekolah = sekolah; this.view = view; this.aksi = aksi;
        view.tambah.setOnAction(e -> tambah());
        view.ubah.setOnAction(e -> ubah());
        view.hapus.setOnAction(e -> hapus());
        view.reset.setOnAction(e -> reset());
        view.cari.textProperty().addListener((o, lama, baru) -> segarkan());
        view.filter.setOnAction(e -> segarkan());
        view.tabel.getSelectionModel().selectedItemProperty().addListener((o, lama, baru) -> isiForm(baru));
        reset();
    }
    /** Menampilkan ulang data sesuai pencarian dan filter. */
    public void segarkan() {
        String kata = view.cari.getText().trim().toLowerCase();
        String jenis = view.filter.getValue();
        view.tabel.setItems(FXCollections.observableArrayList(sekolah.getDaftarOrang())
                .filtered(o -> ("Semua".equals(jenis) || o.getPeran().name().equals(jenis))
                        && (o.getId() + " " + o.getNama() + " " + o.getDetail()).toLowerCase().contains(kata)));
        view.tabel.refresh();
    }
    private void tambah() {
        boolean berhasil = aksi.jalankan(view, () -> sekolah.tambahOrang(view.jenis.getValue(),
                view.id.getText(), view.nama.getText(), view.detail.getText()), "Data ditambahkan.");
        if (berhasil) reset();
    }
    private void ubah() {
        Orang pilihan = view.tabel.getSelectionModel().getSelectedItem();
        if (pilihan == null) {
            Notifikasi.galat("Pilih satu baris dulu.");
        } else if (aksi.jalankan(view, () -> sekolah.ubahOrang(pilihan, view.nama.getText(),
                view.detail.getText()), "Ubahan disimpan.")) {
            reset();
        }
    }
    private void hapus() {
        Orang pilihan = view.tabel.getSelectionModel().getSelectedItem();
        if (pilihan == null) {
            Notifikasi.galat("Pilih satu baris dulu.");
        } else if (Notifikasi.konfirmasi("Hapus " + pilihan.getNama() + "?")
                && aksi.jalankan(view, () -> sekolah.hapusOrang(pilihan), "Data dihapus.")) {
            reset();
        }
    }
    private void isiForm(Orang orang) {
        view.id.setDisable(orang != null);
        view.jenis.setDisable(orang != null);
        if (orang == null) return;
        view.jenis.setValue(orang.getPeran());
        view.id.setText(orang.getId());
        view.nama.setText(orang.getNama());
        view.detail.setText(orang.getDetail());
    }
    private void reset() {
        view.tabel.getSelectionModel().clearSelection();
        view.id.clear();
        view.nama.clear();
        view.detail.clear();
        view.jenis.setValue(Peran.Siswa);
        segarkan();
    }
}
