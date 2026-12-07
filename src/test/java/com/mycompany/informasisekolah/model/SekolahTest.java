package com.mycompany.informasisekolah.model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SekolahTest {
    private Sekolah sekolah;

    @BeforeEach
    void siapkan() {
        sekolah = new Sekolah();
        sekolah.tambahOrang(Peran.Guru, "1", "Budi", "Matematika");
        sekolah.tambahJadwal("Senin", "07.00 - 08.30", "Matematika", "XII A", "Budi");
    }
    @Test
    void tambahSiswaNormal() {
        sekolah.tambahOrang(Peran.Siswa, "2", "Ani", "XII A");
        assertEquals(1, sekolah.hitungPeran(Peran.Siswa));
    }
    @Test
    void idDuplikatAtauBukanAngkaDitolak() {
        assertThrows(IllegalArgumentException.class, () -> sekolah.tambahOrang(Peran.Siswa, "1", "Ani", "X"));
        assertThrows(IllegalArgumentException.class, () -> sekolah.tambahOrang(Peran.Siswa, "a", "Ani", "X"));
    }
    @Test
    void jadwalBeririsanDitolak() {
        assertThrows(IllegalArgumentException.class,
                () -> sekolah.tambahJadwal("Senin", "08.00 - 09.00", "Fisika", "XII A", "Budi"));
    }
    @Test
    void jadwalTepatSetelahnyaDiterima() {
        sekolah.tambahJadwal("Senin", "08.30 - 09.30", "Fisika", "XII A", "Budi");
        assertEquals(2, sekolah.getDaftarJadwal().size());
    }
    @Test
    void jamTidakValidDitolak() {
        assertThrows(IllegalArgumentException.class, () -> RentangJam.dari("25.00 - 26.00"));
        assertThrows(IllegalArgumentException.class, () -> RentangJam.dari("09.00 - 08.00"));
    }
    @Test
    void guruBerjadwalTidakBisaDihapus() {
        Orang guru = sekolah.getDaftarOrang().get(0);
        assertThrows(IllegalStateException.class, () -> sekolah.hapusOrang(guru));
    }
    @Test
    void ubahNamaGuruMemperbaruiJadwal() {
        sekolah.ubahOrang(sekolah.getDaftarOrang().get(0), "Budi S", "Matematika");
        assertEquals("Budi S", sekolah.getDaftarJadwal().get(0).getGuru());
    }
    @Test
    void pengumumanKosongDitolak() {
        assertThrows(IllegalArgumentException.class,
                () -> sekolah.tambahPengumuman(" ", "isi", LocalDate.now()));
    }
    @Test
    void dataTersimpanBisaDimuat() throws IOException {
        PenyimpananData penyimpanan = new PenyimpananData(Files.createTempDirectory("sekolah"));
        penyimpanan.simpan(sekolah);
        assertEquals(1, penyimpanan.muat().getDaftarJadwal().size());
    }
}
