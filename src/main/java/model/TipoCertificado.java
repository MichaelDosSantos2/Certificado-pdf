package model;

public enum TipoCertificado {

    ACTUALIZACION("actualizacion.pdf"),
    CAPACITACION("capacitacion.pdf");

    private String archivoPdf;

    TipoCertificado(String archivoPdf) {
        this.archivoPdf = archivoPdf;
    }

    public String getArchivoPdf() {
        return archivoPdf;
    }  }