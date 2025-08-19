package pe.gob.mef.common.reporte.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import pe.gob.mef.common.reporte.enums.TipoReporte;

public class InfoReporte {
  @NotNull
  private TipoReporte tipoReporte;
  @NotBlank
  private String nombreArchivo;
  @NotBlank
  private String archivoJasper;
  private ParametroReporte parametros;
  private Collection<?> datos;

  public HttpHeaders getHeaders() {
    ValidatorUtil.validate(this);
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(this.tipoReporte.getContentType());
    headers.setContentDisposition(ContentDisposition.attachment()
        .filename(String.format("%s_%s%s", this.nombreArchivo,
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")),
            this.tipoReporte.getExtension()))
        .build());
    return headers;
  }

  InfoReporte(@NotNull TipoReporte tipoReporte, String nombreArchivo, String archivoJasper,
      ParametroReporte parametros, Collection<?> datos) {
    this.tipoReporte = tipoReporte;
    this.nombreArchivo = nombreArchivo;
    this.archivoJasper = archivoJasper;
    this.parametros = parametros;
    this.datos = datos;
  }

  public static InfoReporteBuilder builder() {
    return new InfoReporteBuilder();
  }

  @NotNull
  public TipoReporte tipoReporte() {
    return this.tipoReporte;
  }

  public String nombreArchivo() {
    return this.nombreArchivo;
  }

  public String archivoJasper() {
    return this.archivoJasper;
  }

  public ParametroReporte parametros() {
    return this.parametros;
  }

  public Collection<?> datos() {
    return this.datos;
  }

  public static class InfoReporteBuilder {
    private TipoReporte tipoReporte;
    private String nombreArchivo;
    private String archivoJasper;
    private ParametroReporte parametros;
    private Collection<?> datos;

    InfoReporteBuilder() {}

    public InfoReporteBuilder tipoReporte(@NotNull TipoReporte tipoReporte) {
      this.tipoReporte = tipoReporte;
      return this;
    }

    public InfoReporteBuilder nombreArchivo(String nombreArchivo) {
      this.nombreArchivo = nombreArchivo;
      return this;
    }

    public InfoReporteBuilder archivoJasper(String archivoJasper) {
      this.archivoJasper = archivoJasper;
      return this;
    }

    public InfoReporteBuilder parametros(ParametroReporte parametros) {
      this.parametros = parametros;
      return this;
    }

    public InfoReporteBuilder datos(Collection<?> datos) {
      this.datos = datos;
      return this;
    }

    public InfoReporte build() {
      return new InfoReporte(this.tipoReporte, this.nombreArchivo, this.archivoJasper,
          this.parametros, this.datos);
    }

    public String toString() {
      return "InfoReporte.InfoReporteBuilder(tipoReporte=" + this.tipoReporte + ", nombreArchivo="
          + this.nombreArchivo + ", archivoJasper=" + this.archivoJasper + ", parametros="
          + this.parametros + ", datos=" + this.datos + ")";
    }
  }
}

