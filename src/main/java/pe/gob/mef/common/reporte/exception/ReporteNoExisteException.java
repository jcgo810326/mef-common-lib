package pe.gob.mef.common.reporte.exception;

public class ReporteNoExisteException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  public ReporteNoExisteException(Exception ex) {
    super(ex);
  }
}

