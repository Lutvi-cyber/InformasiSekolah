package com.mycompany.informasisekolah.view;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

/** Dialog pesan dan konfirmasi. */
public final class Notifikasi {
    private Notifikasi() { }

    /** @param pesan penjelasan kesalahan */
    public static void galat(String pesan) {
        Alert alert = new Alert(Alert.AlertType.ERROR, pesan);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
    /**
     * @param pesan pertanyaan
     * @return true jika pengguna memilih Ya
     */
    public static boolean konfirmasi(String pesan) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, pesan, ButtonType.YES, ButtonType.NO);
        alert.setHeaderText(null);
        return alert.showAndWait().filter(ButtonType.YES::equals).isPresent();
    }
}
