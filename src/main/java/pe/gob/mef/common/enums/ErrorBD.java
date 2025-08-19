package pe.gob.mef.common.enums;

public enum ErrorBD {
  CONEXION_BD("001", "Error al conectar a la base de datos."), INTEGRIDAD("002",
      "Error al realizar la operaci\u00f3n. El registro ya existe."), ACCESO("003",
          "Error al tratar de acceder al recurso.");

  private String codigo;
  private String mensaje;

  private ErrorBD(String codigo, String mensaje) {
    this.codigo = codigo;
    this.mensaje = mensaje;
  }

  public String getCodigo() {
    return this.codigo;
  }

  public String getMensaje() {
    return this.mensaje;
  }
}

