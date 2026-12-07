package com.mycompany.informasisekolah.model;

/** Guru: Orang dengan atribut mataPelajaran. */
public class Guru extends Orang {
    private static final long serialVersionUID = 1L;
    private String mataPelajaran;

    /**
     * @param id ID unik
     * @param nama nama lengkap
     * @param mataPelajaran isi atribut mataPelajaran
     */
    public Guru(String id, String nama, String mataPelajaran) { super(id, nama); this.mataPelajaran = mataPelajaran; }
    @Override public Peran getPeran() { return Peran.Guru; }
    @Override public String getDetail() { return mataPelajaran; }
    @Override public void setDetail(String detail) { this.mataPelajaran = detail; }
}
