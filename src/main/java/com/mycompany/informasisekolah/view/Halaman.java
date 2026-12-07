package com.mycompany.informasisekolah.view;

import java.util.function.Function;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/** Tata letak dasar: kartu form di kiri dan kartu data di kanan. */
public abstract class Halaman extends HBox {
    private static final int JARAK = 16;
    private static final int JARAK_KECIL = 4;
    private static final int LEBAR_FORM = 300;
    private final VBox form = kartu();
    private final VBox data = kartu();
    private final Label status = new Label();

    protected Halaman(String judulForm, String judulData) {
        super(JARAK);
        form.setMinWidth(LEBAR_FORM);
        form.setMaxWidth(LEBAR_FORM);
        HBox.setHgrow(data, Priority.ALWAYS);
        status.setWrapText(true);
        status.getStyleClass().add("status");
        form.getChildren().add(judul(judulForm));
        data.getChildren().add(judul(judulData));
        getChildren().addAll(form, data);
    }
    /** @param pesan hasil aksi terakhir */
    public void setStatus(String pesan) { status.setText(pesan); }

    protected void isiForm(Node... isi) {
        form.getChildren().addAll(isi);
        form.getChildren().add(status);
    }
    protected void isiData(Node... isi) { data.getChildren().addAll(isi); }

    protected static VBox kolomIsian(String label, Region input) {
        input.setMaxWidth(Double.MAX_VALUE);
        return new VBox(JARAK_KECIL, new Label(label), input);
    }
    protected static Button tombol(String teks, String gaya) {
        Button b = new Button(teks);
        b.getStyleClass().add(gaya);
        return b;
    }
    protected static <T> void kolom(TableView<T> tabel, String judul, Function<T, String> ambil) {
        TableColumn<T, String> kolom = new TableColumn<>(judul);
        kolom.setCellValueFactory(c -> new SimpleStringProperty(ambil.apply(c.getValue())));
        tabel.getColumns().add(kolom);
    }
    protected static <T> void siapkan(TableView<T> tabel, String pesanKosong) {
        tabel.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tabel.setPlaceholder(new Label(pesanKosong));
        VBox.setVgrow(tabel, Priority.ALWAYS);
    }
    private static VBox kartu() {
        VBox v = new VBox(JARAK_KECIL * 3);
        v.getStyleClass().add("kartu");
        return v;
    }
    private static Label judul(String teks) {
        Label l = new Label(teks);
        l.getStyleClass().add("judul-kartu");
        return l;
    }
}
