package com.mycompany.informasisekolah.model;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Menyimpan dan memuat data (serialization). */
public class PenyimpananData {
    private static final String ORANG = "data_sekolah.dat";
    private static final String JADWAL = "data_jadwal.dat";
    private static final String PENGUMUMAN = "data_pengumuman.dat";
    private final Path folder;

    /** @param folder lokasi file data */
    public PenyimpananData(Path folder) { this.folder = folder; }

    /**
     * @return sekolah berisi data tersimpan
     * @throws IOException jika file rusak atau tidak terbaca
     */
    public Sekolah muat() throws IOException {
        return new Sekolah(baca(ORANG), baca(JADWAL), baca(PENGUMUMAN));
    }
    /**
     * @param sekolah data yang disimpan
     * @throws IOException jika gagal menulis
     */
    public void simpan(Sekolah sekolah) throws IOException {
        tulis(ORANG, sekolah.getDaftarOrang());
        tulis(JADWAL, sekolah.getDaftarJadwal());
        tulis(PENGUMUMAN, sekolah.getDaftarPengumuman());
    }
    private void tulis(String nama, List<?> data) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(folder.resolve(nama)))) {
            out.writeObject(new ArrayList<>(data));
        }
    }
    @SuppressWarnings("unchecked")
    private <T> List<T> baca(String nama) throws IOException {
        Path file = folder.resolve(nama);
        if (!Files.exists(file)) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
            return (List<T>) in.readObject();
        } catch (ClassNotFoundException e) {
            throw new IOException("Format lama pada " + nama, e);
        }
    }
}
