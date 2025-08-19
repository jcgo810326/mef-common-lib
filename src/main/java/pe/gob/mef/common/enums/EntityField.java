package pe.gob.mef.common.enums;

public enum EntityField {
  NOMBRE("getNombre"), DESCRIPCION("getDescripcion");

  private final String metodo;

  private EntityField(String metodo) {
    this.metodo = metodo;
  }

  public String getMetodo() {
    return this.metodo;
  }
}

