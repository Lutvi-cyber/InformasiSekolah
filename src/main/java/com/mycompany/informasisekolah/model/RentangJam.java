package com.mycompany.informasisekolah.model;

import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

/** Rentang jam pelajaran, misalnya 07.00 - 08.30. */
public class RentangJam implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String POLA = "\\d{2}[.:]\\d{2}\\s*-\\s*\\d{2}[.:]\\d{2}";
    private static final String PESAN_SALAH = "Jam harus berformat 07.00 - 08.30 dan selesai setelah mulai.";
    private final LocalTime mulai, selesai;

    private RentangJam(LocalTime mulai, LocalTime selesai) { this.mulai = mulai; this.selesai = selesai; }

    /**
     * @param teks format "07.00 - 08.30"
     * @return rentang jam
     * @throws IllegalArgumentException jika format salah atau selesai tidak setelah mulai
     */
    public static RentangJam dari(String teks) {
        if (!teks.trim().matches(POLA)) throw new IllegalArgumentException(PESAN_SALAH);
        String[] bagian = teks.replace('.', ':').split("-");
        try {
            RentangJam r = new RentangJam(LocalTime.parse(bagian[0].trim()), LocalTime.parse(bagian[1].trim()));
            if (!r.selesai.isAfter(r.mulai)) throw new IllegalArgumentException(PESAN_SALAH);
            return r;
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(PESAN_SALAH, e);
        }
    }
    /**
     * @param lain rentang pembanding
     * @return true jika waktunya beririsan
     */
    public boolean bertabrakan(RentangJam lain) {
        return mulai.isBefore(lain.selesai) && lain.mulai.isBefore(selesai);
    }
    @Override public String toString() { return mulai + " - " + selesai; }
}
