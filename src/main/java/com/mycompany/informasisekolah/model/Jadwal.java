package com.mycompany.informasisekolah.model;

import java.io.Serializable;

/** Satu baris jadwal pelajaran. */
public class Jadwal implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String hari, mapel, kelas;
    private final RentangJam jam;
    private String guru;

    /**
     * @param hari hari pelajaran
     * @param jam rentang jam
     * @param mapel mata pelajaran
     * @param kelas nama kelas
     * @param guru nama pengajar
     */
    public Jadwal(String hari, RentangJam jam, String mapel, String kelas, String guru) {
        this.hari = hari; this.jam = jam; this.mapel = mapel; this.kelas = kelas; this.guru = guru;
    }
    /** @return hari */
    public String getHari() { return hari; }
    /** @return rentang jam */
    public RentangJam getJam() { return jam; }
    /** @return mata pelajaran */
    public String getMapel() { return mapel; }
    /** @return kelas */
    public String getKelas() { return kelas; }
    /** @return nama guru */
    public String getGuru() { return guru; }
    void setGuru(String guru) { this.guru = guru; }
}
