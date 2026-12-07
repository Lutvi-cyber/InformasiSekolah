package com.mycompany.informasisekolah.model;

import java.io.Serializable;

/** Data umum setiap orang di sekolah. */
public abstract class Orang implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private String nama;

    protected Orang(String id, String nama) { this.id = id; this.nama = nama; }
    /** @return ID unik */
    public String getId() { return id; }
    /** @return nama lengkap */
    public String getNama() { return nama; }
    /** @param nama nama baru */
    public void setNama(String nama) { this.nama = nama; }
    /** @return peran orang ini */
    public abstract Peran getPeran();
    /** @return kelas atau mata pelajaran */
    public abstract String getDetail();
    /** @param detail kelas atau mata pelajaran baru */
    public abstract void setDetail(String detail);
}
