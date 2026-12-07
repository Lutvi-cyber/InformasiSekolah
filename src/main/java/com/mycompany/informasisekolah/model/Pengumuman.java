package com.mycompany.informasisekolah.model;

import java.io.Serializable;

/** Pengumuman sekolah. */
public class Pengumuman implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String tanggal, judul, isi;

    /**
     * @param tanggal tanggal terbit
     * @param judul judul
     * @param isi isi pengumuman
     */
    public Pengumuman(String tanggal, String judul, String isi) {
        this.tanggal = tanggal; this.judul = judul; this.isi = isi;
    }
    /** @return tanggal terbit */
    public String getTanggal() { return tanggal; }
    /** @return judul */
    public String getJudul() { return judul; }
    /** @return isi */
    public String getIsi() { return isi; }
}
