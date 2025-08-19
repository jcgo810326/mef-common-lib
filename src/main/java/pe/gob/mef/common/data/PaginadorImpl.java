package pe.gob.mef.common.data;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;
import org.springframework.boot.jackson.JsonComponent;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.PageImpl;

@Configuration
@JsonComponent
public class PaginadorImpl extends JsonSerializer<PageImpl<?>> {
  public void serialize(PageImpl<?> page, JsonGenerator jsonGenerator,
      SerializerProvider serializerProvider) throws IOException {
    jsonGenerator.writeStartObject();
    jsonGenerator.writeObjectField("content", (Object) page.getContent());
    jsonGenerator.writeObjectFieldStart("pagination");
    jsonGenerator.writeBooleanField("first", page.isFirst());
    jsonGenerator.writeBooleanField("last", page.isLast());
    jsonGenerator.writeNumberField("totalPages", page.getTotalPages());
    jsonGenerator.writeNumberField("totalElements", page.getTotalElements());
    jsonGenerator.writeNumberField("pageSize", page.getSize());
    jsonGenerator.writeNumberField("page", page.getNumber());
    jsonGenerator.writeEndObject();
  }
}

