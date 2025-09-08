package pe.gob.mef.common.security.enums;

public enum Claim {
  USERID("userId"), USERNAME("username"), EMAIL("email"), USUARIO("preferred_username"), UNIDADEJECUTORA("unidadejecutora"), TIPO_ENTIDAD(
      "tipoentidad"), ROL("rol"), ROL_NOMBRE(
          "rolnombre"), ROL_DESCRIPCION("roldescripcion"), FUNCION_ENTIDAD("funcion");

  private final String nombre;

  private Claim(String nombre) {
    this.nombre = nombre;
  }

  public String getNombre() {
    return this.nombre;
  }
}

