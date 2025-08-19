package pe.gob.mef.common.data;

import java.lang.reflect.InvocationTargetException;
import pe.gob.mef.common.enums.EntityField;
import pe.gob.mef.common.exception.MetodoNoExisteException;

public class EntityUtil {
  public static String getValor(Object entity, String metodo) {
    if (entity == null || metodo == null) {
      return null;
    }
    try {
      String nombreMetodo = metodo;
      if (!metodo.startsWith("get")) {
        nombreMetodo = String.format("%s%s%s", "get", metodo.substring(0, 1).toUpperCase(),
            metodo.substring(1, metodo.length()));
      }
      return (String) entity.getClass().getDeclaredMethod(nombreMetodo, new Class[0]).invoke(entity,
          new Object[0]);
    } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException
        | SecurityException | InvocationTargetException e1) {
      throw new MetodoNoExisteException();
    }
  }

  public static String getNombre(Object entity) {
    return EntityUtil.getValor(entity, EntityField.NOMBRE.getMetodo());
  }

  public static String getDescripcion(Object entity) {
    return EntityUtil.getValor(entity, EntityField.DESCRIPCION.getMetodo());
  }

  private EntityUtil() {}
}

