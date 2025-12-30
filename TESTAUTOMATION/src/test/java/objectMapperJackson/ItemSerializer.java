package objectMapperJackson;

import java.io.IOException;
import java.util.Map.Entry;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

public class ItemSerializer extends JsonSerializer<Item> {
    @Override
    public void serialize(Item item, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        gen.writeStartObject();

        // Write fixed fields
        gen.writeStringField("itemName", item.getItemName());
        gen.writeNumberField("itemCode", item.getItemCode());

        // Write dynamic fields (flattening the map)
        for (Entry<String, Object> entry : item.getProperties().entrySet()) {
            gen.writeObjectField(entry.getKey(), entry.getValue());
        }

        gen.writeEndObject();
    } 
}


