package controller;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;
import model.Certificado;
import model.TipoCertificado;

public class SeleccionController {

    @FXML
    private ComboBox<TipoCertificado> cmbTipo;

    @FXML
    public void initialize() {

        cmbTipo.getItems().addAll(
                TipoCertificado.values());
    }

    @FXML
    private void continuar() {

        try {

            System.out.println("Entró al método continuar");

            TipoCertificado tipo = cmbTipo.getValue();

            if (tipo == null) {
                System.out.println("No seleccionó ningún tipo.");
                return;
            }

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/pdf-view.fxml"));

            Scene scene = new Scene(loader.load());

            PdfController controller = loader.getController();

            controller.setTipoCertificado(tipo);

            Stage stage = (Stage) cmbTipo.getScene().getWindow();

            stage.setScene(scene);

            System.out.println("Cambio de ventana correcto.");

        } catch (Exception e) {
            e.printStackTrace();
        }}}
    