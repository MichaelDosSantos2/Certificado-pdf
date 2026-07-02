package service;

import java.awt.Color;
import java.io.File;
import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream.AppendMode;

import config.CoordenadasActualizacion;
import model.Certificado;
import model.TipoCertificado;
import util.PdfWriterUtil;

import java.awt.Desktop;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PdfService {

    public void generar(
    		 Certificado certificado,
    		 TipoCertificado tipo)
            throws IOException {
    	 File plantilla =
                 new File(
                         "src/main/resources/pdf/"
                         + tipo.getArchivoPdf());

        PDDocument document =
                PDDocument.load(plantilla);

        PDPage page =
                document.getPage(0);

        PDPageContentStream content =
                new PDPageContentStream(
                        document,
                        page,
                        AppendMode.APPEND,
                        true);
        content.setNonStrokingColor(Color.BLACK);
        
        switch (tipo) {

        case ACTUALIZACION:
        PdfWriterUtil.escribir(
                content,
                certificado.getDni(),
                CoordenadasActualizacion.DNI_X,
                CoordenadasActualizacion.DNI_Y,
                12);

        PdfWriterUtil.escribir(
                content,
                certificado.getProvincia(),
                CoordenadasActualizacion.PROVINCIA_X,
                CoordenadasActualizacion.PROVINCIA_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getAlosdias(),
                CoordenadasActualizacion.alosdias_X,
                CoordenadasActualizacion.alosdias_Y,
                12);

        PdfWriterUtil.escribir(
                content,
                certificado.getFechadecertificado(),
                CoordenadasActualizacion.fechadecertificado_X,
                CoordenadasActualizacion.fechadecertificado_Y,
                12);
        
        PdfWriterUtil.escribir(
        content,
        certificado.getCodigodecertificado(),
        CoordenadasActualizacion. codigodecertificado_X,
        CoordenadasActualizacion. codigodecertificado_Y,
        12);

        PdfWriterUtil.escribir(
                content,
                certificado.getInstitucion(),
                CoordenadasActualizacion.INSTITUCION_X,
                CoordenadasActualizacion.INSTITUCION_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getSerie(),
                CoordenadasActualizacion.serie_X,
                CoordenadasActualizacion.serie_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getNumero(),
                CoordenadasActualizacion.numero_X,
                CoordenadasActualizacion.numero_Y,
                12);
        PdfWriterUtil.escribir(
                content,
                certificado.getCfp(),
                CoordenadasActualizacion.cfp_X,
                CoordenadasActualizacion.cfp_Y,
                15);
        PdfWriterUtil.escribir(
                content,
                certificado.getNombre(),
                CoordenadasActualizacion.nombre_X,
                CoordenadasActualizacion.nombre_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getDia(),
                CoordenadasActualizacion.dia_X,
                CoordenadasActualizacion.dia_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getPerfeccionamiento(),
                CoordenadasActualizacion.perfeccionamiento_X,
                CoordenadasActualizacion.perfeccionamiento_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getDuracion(),
                CoordenadasActualizacion.duracion_X,
                CoordenadasActualizacion.duracion_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getEgreso(),
                CoordenadasActualizacion.egreso_X,
                CoordenadasActualizacion.egreso_Y,
                12);
        
        
        PdfWriterUtil.escribir(
                content,
                certificado.getAnexo(),
                CoordenadasActualizacion.anexo_X,
                CoordenadasActualizacion.anexo_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getCiudad(),
                CoordenadasActualizacion.ciudad_X,
                CoordenadasActualizacion.ciudad_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getDiasDelMes(),
                CoordenadasActualizacion.diasDelMes_X,
                CoordenadasActualizacion.diasDelMes_Y,
                11);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getAnio(),
                CoordenadasActualizacion.anio_X,
                CoordenadasActualizacion.anio_Y,
                12);

        break;

        case CAPACITACION:

            break;
        }






  content.close();

        document.save("certificado_generado.pdf");
        
     // Carpeta donde se guardarán los certificados
        Path carpetaSalida = Paths.get(
                System.getProperty("user.home"),
                "CertificadosCFP"
        );
        
     // Si no existe, la crea
        Files.createDirectories(carpetaSalida);
        
     // Fecha y hora para evitar nombres repetidos
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        
        // Nombre del archivo
        String nombreArchivo =
                "Certificado_" +
                certificado.getDni()
                           .replace(" ", "_") +
                "_" +
                LocalDateTime.now().format(formatter) +
                ".pdf";
        
        // Ruta completa
        Path archivoSalida =
                carpetaSalida.resolve(nombreArchivo);

        // Guardar PDF
        document.save(archivoSalida.toString());
        
        document.close();
        
        // Abrir la carpeta automáticamente
        Desktop.getDesktop().open(carpetaSalida.toFile());
    }
}