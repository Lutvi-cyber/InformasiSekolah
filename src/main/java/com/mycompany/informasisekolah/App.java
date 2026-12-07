package com.mycompany.informasisekolah;

import com.mycompany.informasisekolah.controller.*;
import com.mycompany.informasisekolah.model.*;
import com.mycompany.informasisekolah.view.*;
import java.io.IOException;
import java.nio.file.Path;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/** Titik masuk aplikasi Sistem Informasi SMA Suzuran. */
public class App extends Application {
    private static final int LEBAR = 1080, TINGGI = 680;
    private final Label statistik = new Label();
    private Sekolah sekolah;

    @Override
    public void start(Stage stage) {
        PenyimpananData penyimpanan = new PenyimpananData(Path.of("."));
        try {
            sekolah = penyimpanan.muat();
        } catch (IOException e) {
            Notifikasi.galat("Data tidak terbaca (" + e.getMessage()
                    + "). Pindahkan file .dat ke folder cadangan, lalu jalankan lagi.");
            return;
        }
        Scene scene = new Scene(susunTampilan(penyimpanan), LEBAR, TINGGI);
        scene.getStylesheets().add(App.class.getResource("/gaya.css").toExternalForm());
        stage.setTitle("SMA Suzuran");
        stage.setScene(scene);
        stage.show();
    }
    private BorderPane susunTampilan(PenyimpananData penyimpanan) {
        Aksi aksi = new Aksi(sekolah, penyimpanan, this::perbaruiStatistik);
        OrangView orang = new OrangView();
        JadwalView jadwal = new JadwalView();
        PengumumanView pengumuman = new PengumumanView();
        OrangController orangController = new OrangController(sekolah, orang, aksi);
        JadwalController jadwalController = new JadwalController(sekolah, jadwal, aksi);
        PengumumanController pengumumanController = new PengumumanController(sekolah, pengumuman, aksi);

        TabPane tab = new TabPane(
                buatTab("Siswa & Guru", orang, orangController::segarkan),
                buatTab("Jadwal", jadwal, jadwalController::segarkan),
                buatTab("Pengumuman", pengumuman, pengumumanController::segarkan));
        tab.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Label judul = new Label("SMA Suzuran");
        judul.getStyleClass().add("judul-aplikasi");
        VBox kepala = new VBox(4, judul, statistik);
        kepala.getStyleClass().add("kepala");
        perbaruiStatistik();
        BorderPane akar = new BorderPane(tab);
        akar.setTop(kepala);
        return akar;
    }
    private Tab buatTab(String judul, Halaman isi, Runnable segarkan) {
        Tab tab = new Tab(judul, isi);
        tab.setOnSelectionChanged(e -> {
            if (tab.isSelected()) segarkan.run();
        });
        return tab;
    }
    private void perbaruiStatistik() {
        statistik.setText(String.format("%d siswa, %d guru, %d jadwal, %d pengumuman",
                sekolah.hitungPeran(Peran.Siswa), sekolah.hitungPeran(Peran.Guru),
                sekolah.getDaftarJadwal().size(), sekolah.getDaftarPengumuman().size()));
    }
    /** @param args argumen baris perintah */
    public static void main(String[] args) { launch(args); }
}
