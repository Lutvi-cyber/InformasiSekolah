package com.mycompany.informasisekolah.view;

import com.mycompany.informasisekolah.model.Orang;
import com.mycompany.informasisekolah.model.Peran;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

/** Tampilan data siswa dan guru. */
public class OrangView extends Halaman {
    public final ComboBox<Peran> jenis = new ComboBox<>();
    public final TextField id = new TextField(), nama = new TextField(), detail = new TextField(), cari = new TextField();
    public final ComboBox<String> filter = new ComboBox<>();
    public final TableView<Orang> tabel = new TableView<>();
    public final Button tambah = tombol("Tambah", "utama"), ubah = tombol("Simpan ubahan", "biasa"),
            hapus = tombol("Hapus", "bahaya"), reset = tombol("Kosongkan", "biasa");

    /** Menyusun komponen. */
    public OrangView() {
        super("Isi data", "Daftar siswa dan guru");
        jenis.getItems().setAll(Peran.values());
        id.setPromptText("1001");
        nama.setPromptText("Nama lengkap");
        detail.setPromptText("XII IPA 1 atau Matematika");
        cari.setPromptText("Cari ID, nama, kelas, atau mapel");
        filter.getItems().setAll("Semua", Peran.Siswa.name(), Peran.Guru.name());
        filter.setValue("Semua");
        kolom(tabel, "ID", Orang::getId);
        kolom(tabel, "Nama", Orang::getNama);
        kolom(tabel, "Peran", o -> o.getPeran().name());
        kolom(tabel, "Kelas / Mapel", Orang::getDetail);
        siapkan(tabel, "Belum ada data yang cocok.");
        isiForm(kolomIsian("Jenis", jenis), kolomIsian("ID", id), kolomIsian("Nama", nama),
                kolomIsian("Kelas / Mata pelajaran", detail),
                new HBox(8, tambah, ubah), new HBox(8, hapus, reset));
        HBox.setHgrow(cari, Priority.ALWAYS);
        isiData(new HBox(8, cari, filter), tabel);
    }
}
