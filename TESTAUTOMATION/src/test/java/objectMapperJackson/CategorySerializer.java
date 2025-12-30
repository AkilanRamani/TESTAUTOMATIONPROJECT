package objectMapperJackson;

import java.io.IOException;
import java.util.Map.Entry;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

public class CategorySerializer  extends JsonSerializer<Category> {

    @Override
    public void serialize(Category category, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        gen.writeStartObject(); // Start the JSON object

        // Iterate through the properties map and write each entry
        for (Entry<String, Object> entry : category.getProperties().entrySet()) {
            gen.writeObjectField(entry.getKey(), entry.getValue());
        }

        gen.writeEndObject(); // End the JSON object
    }
}

