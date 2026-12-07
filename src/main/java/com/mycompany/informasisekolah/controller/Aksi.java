package com.mycompany.informasisekolah.controller;

import com.mycompany.informasisekolah.model.PenyimpananData;
import com.mycompany.informasisekolah.model.Sekolah;
import com.mycompany.informasisekolah.view.Halaman;
import com.mycompany.informasisekolah.view.Notifikasi;
import java.io.IOException;

/** Menjalankan perubahan data: validasi, simpan, segarkan, dan tangani error. */
public class Aksi {
    private final Sekolah sekolah;
    private final PenyimpananData penyimpanan;
    private final Runnable setelahBerubah;

    /**
     * @param sekolah model
     * @param penyimpanan penyimpan file
     * @param setelahBerubah dipanggil setelah data berubah
     */
    public Aksi(Sekolah sekolah, PenyimpananData penyimpanan, Runnable setelahBerubah) {
        this.sekolah = sekolah; this.penyimpanan = penyimpanan; this.setelahBerubah = setelahBerubah;
    }
    /**
     * @param halaman halaman asal aksi
     * @param perubahan perubahan pada model
     * @param pesan pesan jika berhasil
     * @return true jika perubahan diterima model
     */
    public boolean jalankan(Halaman halaman, Runnable perubahan, String pesan) {
        try {
            perubahan.run();
        } catch (IllegalArgumentException | IllegalStateException e) {
            Notifikasi.galat(e.getMessage());
            return false;
        }
        try {
            penyimpanan.simpan(sekolah);
            halaman.setStatus(pesan);
        } catch (IOException e) {
            Notifikasi.galat("Data gagal disimpan ke file: " + e.getMessage());
        }
        setelahBerubah.run();
        return true;
    }
}
