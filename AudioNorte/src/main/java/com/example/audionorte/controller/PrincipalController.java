package com.example.audionorte.controller;

import com.example.audionorte.dao.OrdenAudioMySQLDAO;
import com.example.audionorte.model.Grabacion;
import com.example.audionorte.model.OrdenAudio;
import com.example.audionorte.repository.OrdenAudioRepository;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class PrincipalController {

    @FXML private TextField txtBuscar;
    @FXML private TableView<OrdenAudio> tblOrdenes;


    @FXML private TableColumn<OrdenAudio, String> colCodigo;
    @FXML private TableColumn<OrdenAudio, String> colTipo;
    @FXML private TableColumn<OrdenAudio, String> colArtista;
    @FXML private TableColumn<OrdenAudio, String> colEstado;
    @FXML private TableColumn<OrdenAudio, Integer> colValor;


    @FXML private Button btnRegistrar;
    @FXML private Button btnEditar;
    @FXML private Button btnEliminar;

    @FXML private Label lblCantidad;
    @FXML private Label lblTotal;

    private final OrdenAudioRepository repository =
            new OrdenAudioRepository(new OrdenAudioMySQLDAO());

    private final ObservableList<OrdenAudio> datos =
            FXCollections.observableArrayList();

    @FXML public void initialize () {

        colCodigo.setCellValueFactory(
            new PropertyValueFactory<>("codigo"));

        colEstado.setCellValueFactory(
                new PropertyValueFactory<>("estado"));

        colTipo.setCellValueFactory(c ->
                new SimpleStringProperty(
                        c.getValue() instanceof  Grabacion
                        ? "Grabacion" : "Mezcla" ));

        colArtista.setCellValueFactory(c ->
                new SimpleStringProperty(
                        c.getValue().getArtista().getNombre()));

        colValor.setCellValueFactory(c ->
                new SimpleIntegerProperty(
                        c.getValue().calcularValor()).asObject());

        tblOrdenes.setItems(datos);

        txtBuscar.textProperty().addListener(
                (obs, anterior, nuevo) -> buscar());

        cargarDatos();
        }

        private void cargarDatos() {
        datos.setAll(repository.listar());
        actualizarIndicadores();
        buscar();
    }

    private void buscar() {
        datos.setAll(repository.listar(txtBuscar.getText()));
    }

    private void actualizarIndicadores() {

        int total = 0;

        for (OrdenAudio orden : datos) {
            total += orden.calcularValor();
        }

        lblCantidad.setText("Total ordenes: " +  datos.size());
        lblTotal.setText("Valor total: $" + total);

    }
}
