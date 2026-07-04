package controller;

import java.io.File;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import model.Certificado;
import model.TipoCertificado;
import service.PdfService;

import java.util.List;
import java.awt.Desktop;
import java.nio.file.Path;
import java.util.List;


import service.ExcelService;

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
    private PdfService pdfService =
            new PdfService();
    @FXML
    private void generarDesdeExcel() {

        if (certificados == null || certificados.isEmpty()) {

            lblMensaje.setText("Primero seleccione un Excel.");

            return;
        }

        try {

            for (Certificado c : certificados) {

                pdfService.generar(c, tipo);
            }

            lblMensaje.setText(
                    certificados.size() +
                    " certificados generados correctamente.");

        } catch (Exception e) {

            lblMensaje.setText(e.getMessage());
        }
    }
    @FXML
    private void seleccionarPDF() {

        FileChooser chooser =
                new FileChooser();

        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "PDF",
                        "*.pdf"));

        archivoPDF =
                chooser.showOpenDialog(null);

        if (archivoPDF != null) {

            lblArchivo.setText(
                    archivoPDF.getName());
        }
    }
    
    @FXML
    private Label lblTipo;
    
    @FXML
    private Label lblExcel;

    private File archivoExcel;

    private List<Certificado> certificados;

    private ExcelService excelService =
            new ExcelService();
    
    private TipoCertificado tipo;

    public void setTipoCertificado(
            TipoCertificado tipo) {

        this.tipo = tipo;

        lblTipo.setText(
                "Certificado: " + tipo.name());
    }

    @FXML
    private void volverAlMenu() throws Exception {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/view/seleccion-view.fxml"));
        Parent root = loader.load();
        
        Stage stage = (Stage) lblTipo.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    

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
        }}
            @FXML
            private void seleccionarExcel() {

                try {

                    FileChooser chooser = new FileChooser();

                    chooser.getExtensionFilters().add(

                            new FileChooser.ExtensionFilter(

                                    "Excel",

                                    "*.xlsx"));

                    archivoExcel = chooser.showOpenDialog(null);

                    if (archivoExcel != null) {
                    	certificados = excelService.leerExcel(
                    	        archivoExcel,
                    	        tipo);
                       
                       
                        lblExcel.setText(

                                archivoExcel.getName()

                                + " (" +

                                certificados.size()

                                + " registros)");

                        lblMensaje.setText(

                                "Excel cargado correctamente.");

                    }
                    
        } catch (Exception e) {

            lblMensaje.setText(
                    e.getMessage());
        }
            }}