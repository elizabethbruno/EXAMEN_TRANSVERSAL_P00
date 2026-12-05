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
import com.example.audionorte.model.OrdenAudio;
import com.example.audionorte.model.Grabacion;
import com.example.audionorte.model.Mezcla;
import javafx.stage.Stage;
import javafx.scene.control.Alert;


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

    private OrdenAudio ordenActual;
    private boolean guardado =false;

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

    public void prepararRegistro(){
        ordenActual =null;
        guardado =false;
        txtCodigo.setEditable(true);

        cmbEstado.setValue("PENDIENTE");
        cmbEstado.setDisable(true);
    }

    public void prepararEdicion (OrdenAudio orden){
        ordenActual=orden;
        guardado =false;
        txtCodigo.setText(orden.getCodigo());
        txtCodigo.setEditable(false);
        txtDescripcion.setText(orden.getDescripcion());
        txtSesiones.setText(String.valueOf(orden.getCantidadSesiones()));

        for (Artista artista : cmbArtista.getItems()) {
            if (artista.getCodigo().equals(orden.getArtista().getCodigo())) {
                cmbArtista.setValue(artista);
                break;
            }
        }
        if (orden instanceof Grabacion grabacion) {
            cmbTipo.setValue("GRABACION");
            txtPistas.setText(String.valueOf(grabacion.getPistas()));
            cmbFormato.setValue(grabacion.getFormato());
        }else if (orden instanceof Mezcla mezcla) {
            cmbTipo.setValue("MEZCLA");
            cmbGenero.setValue(mezcla.getGenero());
            cmbEntrega.setValue(mezcla.getEntrega());
        }
        if(orden.getEstado().equals("PENDIENTE")){
            cmbEstado.getItems().setAll("PENDIENTE","EN_PROCESO");
        } else if (orden.getEstado().equals("EN_PROCESO")){
            cmbEstado.getItems().setAll("EN_PROCESO","FINALIZADA");
        }
        cmbEstado.setValue(orden.getEstado());
        cmbEstado.setDisable(false);

        cambiarTipo();
    }

    public boolean isGuardado() {
        return guardado;
    }

    @FXML
    private void cancelar(){
        guardado =false;
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void guardar(){
        try {
            String codigo = txtCodigo.getText().trim();
            String descripcion = txtDescripcion.getText().trim();
            int sesiones = Integer.parseInt(txtSesiones.getText().trim());
            String tipo =cmbTipo.getValue();
            String estado =cmbEstado.getValue();

            Artista artista = cmbArtista.getValue();

            String codigoArtista = txtCodigoArtista.getText().trim();
            String nombreArtista = txtNombreArtista.getText().trim();
            String correoArtista = txtCorreoArtista.getText().trim();

            boolean artistaNuevo =!codigoArtista.isEmpty() || !nombreArtista.isEmpty() || !correoArtista.isEmpty();
            if (artistaNuevo) {
                artista =new Artista(codigoArtista, nombreArtista, correoArtista);
            }
            if (artista ==null){
                throw new IllegalArgumentException("Debe seleccionar o registrar un artista");
            }
            OrdenAudio orden;
            if ("GRABACION".equals(tipo)) {
                int pistas = Integer.parseInt(txtPistas.getText().trim());
                String formato = cmbFormato.getValue();

                orden = new Grabacion(codigo,descripcion,sesiones,estado,artista,pistas,formato);
            } else if ("MEZCLA".equals(tipo)) {
                String genero = cmbGenero.getValue();
                String entrega = cmbEntrega.getValue();

                orden = new Mezcla(codigo,descripcion,sesiones,estado,artista,genero,entrega);
            } else {
                throw new IllegalArgumentException("Debe seleccionar un tipo de orden");
            }

            if (ordenActual == null && ordenRepository.buscar(codigo) != null){
                throw new IllegalArgumentException("El código de orden ya existe");
            }
            if (artistaNuevo){
                artistaRepository.guardar(artista);
            }
            if (ordenActual ==null){
                ordenRepository.guardar(orden);
            }else {
                ordenRepository.actualizar(orden);
            }
            guardado =true;

            Stage stage = (Stage) btnGuardar.getScene().getWindow();
            stage.close();
        } catch (NumberFormatException e) {
            Alert error = new Alert(Alert.AlertType.ERROR);
            error.setContentText("Las sesiones y pistas deben ser números enteros");
            error.showAndWait();
        } catch (IllegalArgumentException | IllegalStateException e) {
            Alert error = new Alert(Alert.AlertType.ERROR);
            error.setContentText(e.getMessage());
            error.showAndWait();
        }
    }
}