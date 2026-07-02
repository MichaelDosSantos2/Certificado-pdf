package controller;

import java.io.File;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.stage.FileChooser;

import model.Certificado;
import model.TipoCertificado;
import service.PdfService;

public class PdfController {


    @FXML
    private TextField txtDni;
    
    @FXML
    private TextField txtCodigodecertificado;
    
    @FXML
    private TextField  txtFechadecertificado;

    @FXML
    private TextField txtProvincia;
    
    @FXML
    private TextField txtAnexo;

    @FXML
    private TextField txtCurso;

    @FXML
    private TextField txtInstitucion;
    
    @FXML
    private TextField txtAlosdias;
    
    @FXML
    private TextField txtSerie;
    
    @FXML
    private TextField txtNumero;
    
    @FXML
    private TextField txtCfp;
    
    @FXML
    private TextField txtNombre;
    
    @FXML
    private TextField txtDia;
    
    @FXML
    private TextField txtPerfeccionamiento;
    
    @FXML
    private TextField txtEgreso;
    
    @FXML
    private TextField txtCiudad;
    
    @FXML
    private TextField txtDiasDelMes;
    
    @FXML
    private TextField txtDuracion;
    
    @FXML
    private TextField txtAnio;

    @FXML
    private Label lblArchivo;

    @FXML
    private Label lblMensaje;

    private File archivoPDF;
    
    @FXML
    private Label lblTipo;
    
    private TipoCertificado tipo;

    public void setTipoCertificado(
            TipoCertificado tipo) {

        this.tipo = tipo;

        lblTipo.setText(
                "Certificado: " + tipo.name());
    }

    private PdfService pdfService =
            new PdfService();

    

    @FXML
    private void generarCertificado() {

        try {

            Certificado c =
                    new Certificado();

            c.setDni(
                    txtDni.getText());

            c.setProvincia(
                    txtProvincia.getText());

            c.setCodigodecertificado(
                    txtCodigodecertificado.getText());

            c.setInstitucion(
                    txtInstitucion.getText());
            
            c.setSerie(
                    txtSerie.getText());
            
            c.setAnexo(
                    txtAnexo.getText());
            
            c.setNumero(
                    txtNumero.getText());
            
            c.setCfp(
                    txtCfp.getText());
            
            c.setNombre(
                    txtNombre.getText());
            
            
            c.setAlosdias(
                    txtAlosdias.getText());
            
            c.setDia(
                    txtDia.getText());
            
            c.setPerfeccionamiento(
                    txtPerfeccionamiento.getText());
            
            c.setDuracion(
                    txtDuracion.getText());
            
            c.setEgreso(
                    txtEgreso.getText());
            
            c.setCiudad(
                    txtCiudad.getText());
            
            c.setFechadecertificado(
                    txtFechadecertificado.getText());
            
            c.setDiasDelMes(
                    txtDiasDelMes.getText());
            
            c.setAnio(
                    txtAnio.getText());

            pdfService.generar(
                    c,
                    tipo);

            lblMensaje.setText(
                    "PDF generado");

        } catch (Exception e) {

            lblMensaje.setText(
                    e.getMessage());
        }
    }
}