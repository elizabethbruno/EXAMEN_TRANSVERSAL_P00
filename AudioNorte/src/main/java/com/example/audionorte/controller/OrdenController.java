package com.example.audionorte.controller;

import com.example.audionorte.repository.OrdenAudioRepository;
import com.example.audionorte.dao.ArtistaMySQLDAO;
import com.example.audionorte.dao.OrdenAudioMySQLDAO;
import com.example.audionorte.model.Artista;
import com.example.audionorte.repository.ArtistaRepository;
import javafx.util.StringConverter;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class OrdenController {
    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtDescripcion;
    @FXML
    private TextField txtSesiones;

    @FXML
    private ComboBox<Artista> cmbArtista;
    @FXML
    private ComboBox<String> cmbTipo;
    @FXML
    private ComboBox<String> cmbEstado;

    @FXML
    private TextField txtCodigoArtista;
    @FXML
    private TextField txtNombreArtista;
    @FXML
    private TextField txtCorreoArtista;

    @FXML
    private TextField txtPistas;
    @FXML
    private ComboBox<String> cmbFormato;
    @FXML
    private ComboBox<String> cmbGenero;
    @FXML
    private ComboBox<String> cmbEntrega;

    @FXML
    private Button btnGuardar;
    @FXML
    private Button btnCancelar;

    private final ArtistaRepository artistaRepository =
            new ArtistaRepository(new ArtistaMySQLDAO());

    private final OrdenAudioRepository ordenRepository =
            new OrdenAudioRepository(new OrdenAudioMySQLDAO());

    @FXML
    public void initialize() {
        cmbArtista.getItems().setAll(artistaRepository.listar());

        cmbArtista.setConverter(new StringConverter<Artista>() {

            @Override
            public String toString(Artista artista){
                return artista ==null?"":
                        artista.getNombre();
            }

            @Override
            public Artista fromString(String texto) {
                return null;
            }
        });
        cmbTipo.getItems().setAll("GRABACION", "MEZCLA");
        cmbEstado.getItems().setAll("PENDIENTE", "EN_PROCESO", "FINALIZADA");
        cmbFormato.getItems().setAll("MONO", "ESTEREO");
        cmbGenero.getItems().setAll("VOZ", "INSTRUMENTAL");
        cmbEntrega.getItems().setAll("DIGITAL", "MASTERIZADA");

        cmbEstado.setValue("PENDIENTE");
        cmbEstado.setDisable(true);

        cmbTipo.setOnAction(e-> cambiarTipo());
        cambiarTipo();
    }

    private void cambiarTipo(){
        boolean grabacion=
                "GRABACION".equals(cmbTipo.getValue());
        boolean mezcla =
                "MEZCLA".equals(cmbTipo.getValue());

        txtPistas.setDisable(!grabacion);
        cmbFormato.setDisable(!grabacion);

        cmbGenero.setDisable(!mezcla);
        cmbEntrega.setDisable(!mezcla);
    }
}