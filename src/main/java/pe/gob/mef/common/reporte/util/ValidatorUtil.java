package pe.gob.mef.common.reporte.util;

import java.util.Set;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validation;

public class ValidatorUtil {
  public static final void validate(Object obj) {
    Set constrainViolations =
        Validation.buildDefaultValidatorFactory().getValidator().validate(obj, new Class[0]);
    if (!constrainViolations.isEmpty()) {
      throw new ConstraintViolationException(constrainViolations);
    }
  }

  private ValidatorUtil() {}
}

