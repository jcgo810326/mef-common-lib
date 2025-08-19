package pe.gob.mef.common.reporte.enums;

import org.springframework.http.MediaType;

public enum TipoReporte {
  PDF("pdf", MediaType.APPLICATION_PDF), EXCEL("xlsx", MediaType.APPLICATION_OCTET_STREAM), CSV(
      "csv", MediaType.TEXT_PLAIN), DOCX("docx", MediaType.APPLICATION_OCTET_STREAM);

  private final String extension;
  private final MediaType contentType;

  private TipoReporte(String extension, MediaType contentType) {
    this.extension = extension;
    this.contentType = contentType;
  }

  public String getExtension() {
    return String.format(".%s", this.extension);
  }

  public MediaType getContentType() {
    return this.contentType;
  }
}

