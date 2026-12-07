package com.mycompany.informasisekolah.view;

import com.mycompany.informasisekolah.model.Jadwal;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;

/** Tampilan jadwal pelajaran. */
public class JadwalView extends Halaman {
    public final ComboBox<String> hari = new ComboBox<>(), guru = new ComboBox<>(), filter = new ComboBox<>();
    public final TextField jam = new TextField(), mapel = new TextField(), kelas = new TextField();
    public final TableView<Jadwal> tabel = new TableView<>();
    public final Button tambah = tombol("Tambah", "utama"), hapus = tombol("Hapus", "bahaya");

    /** Menyusun komponen. */
    public JadwalView() {
        super("Jadwal baru", "Jadwal pelajaran");
        jam.setPromptText("07.00 - 08.30");
        mapel.setPromptText("Matematika");
        kelas.setPromptText("XII IPA 1");
        guru.setPromptText("Pilih guru");
        kolom(tabel, "Hari", Jadwal::getHari);
        kolom(tabel, "Jam", j -> j.getJam().toString());
        kolom(tabel, "Mata pelajaran", Jadwal::getMapel);
        kolom(tabel, "Kelas", Jadwal::getKelas);
        kolom(tabel, "Guru", Jadwal::getGuru);
        siapkan(tabel, "Belum ada jadwal.");
        isiForm(kolomIsian("Hari", hari), kolomIsian("Jam", jam), kolomIsian("Mata pelajaran", mapel),
                kolomIsian("Kelas", kelas), kolomIsian("Guru", guru), new HBox(8, tambah, hapus));
        isiData(filter, tabel);
    }
}
