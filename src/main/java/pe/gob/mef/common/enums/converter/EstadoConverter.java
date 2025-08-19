package pe.gob.mef.common.enums.converter;

import java.util.stream.Stream;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import pe.gob.mef.common.enums.Estado;
import pe.gob.mef.common.exception.EstadoNoExisteException;

@Converter(autoApply = true)
public class EstadoConverter implements AttributeConverter<Estado, String> {
  public String convertToDatabaseColumn(Estado attribute) {
    if (attribute == null) {
      return null;
    }
    return attribute.getNombre();
  }

  public Estado convertToEntityAttribute(String dbData) {
    if (dbData == null) {
      return null;
    }
    return Stream.of(Estado.values()).filter(c -> c.getNombre().equals(dbData)).findFirst()
        .orElseThrow(EstadoNoExisteException::new);
  }
}

