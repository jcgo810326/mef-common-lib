package pe.gob.mef.common.enums;

public enum ErrorValidacion {
  PARAMETRO("100",
      "Su solicitud requiere que agregue o corrija sus par\u00e1metros. Por favor, revise el detalle"), METODO_NO_EXISTE(
          "101", "El m\u00e9todo que est\u00e1 intentando usar no existe."), TIPO_DATO_INCORRECTO(
              "102", "El tipo de dato del par\u00e1metro %s es incorrecto."), ARGUMENTO_INVALIDO(
                  "103", "%s");

  private String codigo;
  private String mensaje;

  private ErrorValidacion(String codigo, String mensaje) {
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

