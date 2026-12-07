package com.mycompany.informasisekolah.model;

/** Siswa: Orang dengan atribut kelas. */
public class Siswa extends Orang {
    private static final long serialVersionUID = 1L;
    private String kelas;

    /**
     * @param id ID unik
     * @param nama nama lengkap
     * @param kelas isi atribut kelas
     */
    public Siswa(String id, String nama, String kelas) { super(id, nama); this.kelas = kelas; }
    @Override public Peran getPeran() { return Peran.Siswa; }
    @Override public String getDetail() { return kelas; }
    @Override public void setDetail(String detail) { this.kelas = detail; }
}
