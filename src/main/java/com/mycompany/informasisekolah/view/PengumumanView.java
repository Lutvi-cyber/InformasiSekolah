package com.mycompany.informasisekolah.view;

import com.mycompany.informasisekolah.model.Pengumuman;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;

/** Tampilan papan pengumuman. */
public class PengumumanView extends Halaman {
    public final TextField judul = new TextField();
    public final TextArea isi = new TextArea(), baca = new TextArea();
    public final TableView<Pengumuman> tabel = new TableView<>();
    public final Button terbitkan = tombol("Terbitkan", "utama"), hapus = tombol("Hapus", "bahaya");

    /** Menyusun komponen. */
    public PengumumanView() {
        super("Tulis pengumuman", "Papan pengumuman");
        isi.setWrapText(true);
        baca.setWrapText(true);
        baca.setEditable(false);
        baca.setPromptText("Pilih pengumuman untuk membaca isinya.");
        kolom(tabel, "Tanggal", Pengumuman::getTanggal);
        kolom(tabel, "Judul", Pengumuman::getJudul);
        siapkan(tabel, "Belum ada pengumuman.");
        isiForm(kolomIsian("Judul", judul), kolomIsian("Isi", isi), new HBox(8, terbitkan, hapus));
        isiData(tabel, baca);
    }
}
