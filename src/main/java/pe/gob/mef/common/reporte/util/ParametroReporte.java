package pe.gob.mef.common.reporte.util;

import java.util.HashMap;
import java.util.Map;
import org.springframework.util.Assert;

public class ParametroReporte {
  private Map<String, Object> parametros = new HashMap<String, Object>();

  public static ParametroReporte builder() {
    return new ParametroReporte();
  }

  public ParametroReporte add(String key, Object valor) {
    Assert.hasLength((String) key,
        (String) "El key del par\u00e1metro no puede ser nulo o vac\u00edo");
    this.parametros.put(key, valor);
    return this;
  }

  public Map<String, Object> getMap() {
    return this.parametros;
  }
}

