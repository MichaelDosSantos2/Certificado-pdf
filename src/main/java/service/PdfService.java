package service;
import java.io.InputStream;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream.AppendMode;

import config.CoordenadasActualizacion;

import model.Certificado;

import model.TipoCertificado;
import util.PdfWriterUtil;

public class PdfService {

	 public Path generar(
			 Certificado certificado,
	            TipoCertificado tipo)
            throws IOException {
    	 

		 InputStream plantillaStream = getClass().getResourceAsStream(
			        "/pdf/" + tipo.getArchivoPdf());
			PDDocument document = PDDocument.load(plantillaStream);

         PDPage page =
                 document.getPage(0);


        PDPageContentStream content =
                new PDPageContentStream(
                        document,
                        page,
                        AppendMode.APPEND,
                        true, true);
        
        
        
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
        case TRAYECTORIA:

            // Cuando releves las coordenadas
            // del segundo certificado.

            break;
        case MINISTERIALES:
/*
         	PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getSerie(),
                    CoordenadasMinisteriales.SERIE_X,
                    CoordenadasMinisteriales.SERIE_Y,
                    14);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getNumeroCertificado(),
                    CoordenadasMinisteriales.NCERTIFICADO_X,
                    CoordenadasMinisteriales.NCERTIFICADO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getCodigoCertificado(),
                    CoordenadasMinisteriales.CCODIGO_X,
                    CoordenadasMinisteriales.CCODIGO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getAñoCertificado(),
                    CoordenadasMinisteriales.AÑOCERT_X,
                    CoordenadasMinisteriales.AÑOCERT_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getAnexo(),
                    CoordenadasMinisteriales.ANEXO_X,
                    CoordenadasMinisteriales.ANEXO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getNumeroCentroFormacion(),
                    CoordenadasMinisteriales.NUMEROCENTRO_X,
                    CoordenadasMinisteriales.NUMEROCENTRO_Y,
                    14);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getNombre(),
                    CoordenadasMinisteriales.NOMBRE_X,
                    CoordenadasMinisteriales.NOMBRE_Y,
                    12);
            
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getDni(),
                    CoordenadasMinisteriales.DNI_X,
                    CoordenadasMinisteriales.DNI_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getFechaNacimiento(),
                    CoordenadasMinisteriales.FNACIMIENTO_X,
                    CoordenadasMinisteriales.FNACIMIENTO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getProvinciaNacimiento(),
                    CoordenadasMinisteriales.PNACIMIENTO_X,
                    CoordenadasMinisteriales.PNACIMIENTO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getCiudad(),
                    CoordenadasMinisteriales.CIUDAD_X,
                    CoordenadasMinisteriales.CIUDAD_Y,
                    10);

           
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getDia(),
                    CoordenadasMinisteriales.DIA_X,
                    CoordenadasMinisteriales.DIA_Y,
                    12);

            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getMes(),
                    CoordenadasMinisteriales.MES_X,
                    CoordenadasMinisteriales.MES_Y,
                    10);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getAño(),
                    CoordenadasMinisteriales.AÑO_X,
                    CoordenadasMinisteriales.AÑO_Y,
                    12);

           
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getArea(),
                    CoordenadasMinisteriales.AREA_X,
                    CoordenadasMinisteriales.AREA_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getTipoCertificado(),
                    CoordenadasMinisteriales.TCERTIFICADO_X,
                    CoordenadasMinisteriales.TCERTIFICADO_Y,
                    14);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getHorasReloj(),
                    CoordenadasMinisteriales.HRELOJ_X,
                    CoordenadasMinisteriales.HRELOJ_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getFechaEgreso(),
                    CoordenadasMinisteriales.FEGRESO_X,
                    CoordenadasMinisteriales.FEGRESO_Y,
                    12);
            break;
         
/*
            
        case CAPACITACION:
/*
        	 PdfWriterUtil.escribir(
                     content,
                     certificado.getSerie(),
                     CoordenadasActualizacion.SERIE_X,
                     CoordenadasActualizacion.SERIE_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getIdentificador_1(),
                     CoordenadasActualizacion.IDENTIFICADOR_1_X,
                     CoordenadasActualizacion.IDENTIFICADOR_1_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getIdentificador_2(),
                     CoordenadasActualizacion.IDENTIFICADOR_2_X,
                     CoordenadasActualizacion.IDENTIFICADOR_2_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getIdentificador_3(),
                     CoordenadasActualizacion.IDENTIFICADOR_3_X,
                     CoordenadasActualizacion.IDENTIFICADOR_3_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getCfp_numero(),
                     CoordenadasActualizacion.CFP_NUMERO_X,
                     CoordenadasActualizacion.CFP_NUMERO_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getNombre(),
                     CoordenadasActualizacion.NOMBRE_X,
                     CoordenadasActualizacion.NOMBRE_Y,
                     12);

             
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
                     certificado.getFecha_nacimiento(),
                     CoordenadasActualizacion.FECHA_NACIMIENTO_X,
                     CoordenadasActualizacion.FECHA_NACIMIENTO_Y,
                     12);

             PdfWriterUtil.escribir(
                     content,
                     certificado.getCurso(),
                     CoordenadasActualizacion.CURSO_X,
                     CoordenadasActualizacion.CURSO_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getArea(),
                     CoordenadasActualizacion.AREA_X,
                     CoordenadasActualizacion.AREA_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getAnexo(),
                     CoordenadasActualizacion.ANEXO_X,
                     CoordenadasActualizacion.ANEXO_Y,
                     12);
             
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getDuracion_hs(),
                     CoordenadasActualizacion.DURACION_HS_X,
                     CoordenadasActualizacion.DURACION_HS_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getFecha_egreso(),
                     CoordenadasActualizacion.FECHA_EGRESO_X,
                     CoordenadasActualizacion.FECHA_EGRESO_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getLocalidad(),
                     CoordenadasActualizacion.LOCALIDAD_X,
                     CoordenadasActualizacion.LOCALIDAD_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getDia_emision(),
                     CoordenadasActualizacion.DIA_EMISION_X,
                     CoordenadasActualizacion.DIA_EMISION_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getMes_emision(),
                     CoordenadasActualizacion.MES_EMISION_X,
                     CoordenadasActualizacion.MES_EMISION_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     certificado.getAnio_emision(),
                     CoordenadasActualizacion.ANIO_EMISION_X,
                     CoordenadasActualizacion.ANIO_EMISION_Y,
                     12);
             
/* */
            break;
        }
      content.close();

       
        
     
        Path carpetaSalida = Paths.get(
                System.getProperty("user.home"),
                "CertificadosCFP"
        );
        
    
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
        
        return archivoSalida;
}

/****************ASI QUEDARIA CON EL SWITCH*********************************/

 

   

        // 1. Abrir la plantilla PDF

        // 2. Crear el PDDocument

        // 3. Obtener la primera página

        // 4. Crear el PDPageContentStream

   

        // 5. Cerrar ContentStream

        // 6. Guardar PDF

        // 7. Cerrar documento
    

    // =====================================================
    // CAPACITACION
    // =====================================================

    private void escribirCapacitacion(
            PDPageContentStream content,
            Certificado certificado)
            throws IOException {

        // Todo el código del certificado Capacitación
        // (el case completo que hoy tienen los alumnos)

    }

    // =====================================================
    // ACTUALIZACION
    // =====================================================

    private void escribirActualizacion(
            PDPageContentStream content,
            Certificado certificado)
            throws IOException {

        // Todo el código del certificado Actualización

    }

    // =====================================================
    // MINISTERIALES
    // =====================================================

    private void escribirMinisteriales(
            PDPageContentStream content,
            Certificado certificado)
            throws IOException {

        // Todo el código del certificado Ministeriales

    }

    // =====================================================
    // TRAYECTORIA
    // =====================================================

    private void escribirTrayectoria(
            PDPageContentStream content,
            Certificado certificado)
            throws IOException {

        // Todo el código del certificado Trayectoria

    }

}
 