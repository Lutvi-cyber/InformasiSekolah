package com.mycompany.informasisekolah.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/** Data sekolah beserta aturan bisnisnya. */
public class Sekolah {
    private static final String POLA_ID = "\\d+";
    private static final DateTimeFormatter FORMAT_TANGGAL = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private final List<Orang> daftarOrang;
    private final List<Jadwal> daftarJadwal;
    private final List<Pengumuman> daftarPengumuman;

    /** Membuat sekolah tanpa data. */
    public Sekolah() { this(new ArrayList<>(), new ArrayList<>(), new ArrayList<>()); }

    /**
     * @param orang data siswa dan guru
     * @param jadwal data jadwal
     * @param pengumuman data pengumuman
     */
    public Sekolah(List<Orang> orang, List<Jadwal> jadwal, List<Pengumuman> pengumuman) {
        daftarOrang = orang; daftarJadwal = jadwal; daftarPengumuman = pengumuman;
    }
    /** @return semua siswa dan guru */
    public List<Orang> getDaftarOrang() { return daftarOrang; }
    /** @return semua jadwal */
    public List<Jadwal> getDaftarJadwal() { return daftarJadwal; }
    /** @return semua pengumuman, terbaru di atas */
    public List<Pengumuman> getDaftarPengumuman() { return daftarPengumuman; }

    /**
     * @param peran Siswa atau Guru
     * @return jumlah orang dengan peran tersebut
     */
    public long hitungPeran(Peran peran) {
        return daftarOrang.stream().filter(o -> o.getPeran() == peran).count();
    }
    /** @return nama semua guru */
    public List<String> getNamaGuru() {
        return daftarOrang.stream().filter(o -> o.getPeran() == Peran.Guru)
                .map(Orang::getNama).collect(Collectors.toList());
    }
    /**
     * @param peran jenis data
     * @param id ID angka yang unik
     * @param nama nama lengkap
     * @param detail kelas atau mata pelajaran
     * @throws IllegalArgumentException jika kosong, ID bukan angka, atau ID duplikat
     */
    public void tambahOrang(Peran peran, String id, String nama, String detail) {
        wajibDiisi(id, nama, detail);
        String idBersih = id.trim();
        if (!idBersih.matches(POLA_ID)) throw new IllegalArgumentException("ID harus berupa angka.");
        if (daftarOrang.stream().anyMatch(o -> o.getId().equals(idBersih))) {
            throw new IllegalArgumentException("ID " + idBersih + " sudah dipakai.");
        }
        daftarOrang.add(peran == Peran.Siswa
                ? new Siswa(idBersih, nama.trim(), detail.trim())
                : new Guru(idBersih, nama.trim(), detail.trim()));
    }
    /**
     * Mengubah data. Nama guru di jadwal ikut diperbarui agar tetap konsisten.
     *
     * @param orang data yang diubah
     * @param nama nama baru
     * @param detail kelas atau mata pelajaran baru
     * @throws IllegalArgumentException jika ada kolom kosong
     */
    public void ubahOrang(Orang orang, String nama, String detail) {
        wajibDiisi(nama, detail);
        if (orang.getPeran() == Peran.Guru) {
            daftarJadwal.stream().filter(j -> j.getGuru().equals(orang.getNama()))
                    .forEach(j -> j.setGuru(nama.trim()));
        }
        orang.setNama(nama.trim());
        orang.setDetail(detail.trim());
    }
    /**
     * @param orang data yang dihapus
     * @throws IllegalStateException jika guru masih punya jadwal
     */
    public void hapusOrang(Orang orang) {
        boolean mengajar = orang.getPeran() == Peran.Guru
                && daftarJadwal.stream().anyMatch(j -> j.getGuru().equals(orang.getNama()));
        if (mengajar) throw new IllegalStateException("Hapus dulu jadwal milik guru ini.");
        daftarOrang.remove(orang);
    }
    /**
     * @param hari hari pelajaran
     * @param jam teks rentang jam
     * @param mapel mata pelajaran
     * @param kelas kelas
     * @param guru nama guru
     * @throws IllegalArgumentException jika data tidak valid atau jadwal bentrok
     */
    public void tambahJadwal(String hari, String jam, String mapel, String kelas, String guru) {
        wajibDiisi(hari, jam, mapel, kelas, guru);
        Jadwal baru = new Jadwal(hari, RentangJam.dari(jam), mapel.trim(), kelas.trim(), guru);
        daftarJadwal.stream().filter(lama -> bentrok(lama, baru)).findFirst().ifPresent(lama -> {
            throw new IllegalArgumentException("Bentrok dengan " + lama.getMapel() + " kelas "
                    + lama.getKelas() + " (" + lama.getJam() + ", " + lama.getGuru() + ").");
        });
        daftarJadwal.add(baru);
    }
    /**
     * @param judul judul pengumuman
     * @param isi isi pengumuman
     * @param tanggal tanggal terbit
     * @throws IllegalArgumentException jika judul atau isi kosong
     */
    public void tambahPengumuman(String judul, String isi, LocalDate tanggal) {
        wajibDiisi(judul, isi);
        daftarPengumuman.add(0, new Pengumuman(tanggal.format(FORMAT_TANGGAL), judul.trim(), isi.trim()));
    }
    private boolean bentrok(Jadwal a, Jadwal b) {
        boolean waktuSama = a.getHari().equals(b.getHari()) && a.getJam().bertabrakan(b.getJam());
        return waktuSama && (a.getKelas().equalsIgnoreCase(b.getKelas()) || a.getGuru().equals(b.getGuru()));
    }
    private void wajibDiisi(String... nilai) {
        for (String n : nilai) {
            if (n == null || n.trim().isEmpty()) throw new IllegalArgumentException("Semua kolom wajib diisi.");
        }
    }
}
