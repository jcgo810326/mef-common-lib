package pe.gob.mef.common.reporte.exception;

public class GeneracionReporteException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  public GeneracionReporteException(Exception ex) {
    super(ex);
  }
}

