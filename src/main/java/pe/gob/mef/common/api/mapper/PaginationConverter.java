package pe.gob.mef.common.api.mapper;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.mapstruct.Qualifier;

@Target(value = {ElementType.METHOD})
@Retention(value = RetentionPolicy.CLASS)
@Qualifier
public @interface PaginationConverter {
}

