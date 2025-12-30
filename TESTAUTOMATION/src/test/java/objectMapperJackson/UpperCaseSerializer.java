package objectMapperJackson;

import java.io.IOException;
import java.lang.reflect.Field;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

public class UpperCaseSerializer extends StdSerializer<Object> {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public UpperCaseSerializer() {
        super(Object.class);
    } 



	@Override
	public void serialize(Object value, JsonGenerator gen, SerializerProvider provider) throws IOException {
		 gen.writeStartObject();
	        
	        // Reflect through each field in the class
	        for (Field field : value.getClass().getDeclaredFields()) {
	            field.setAccessible(true);
	            try {
	                Object fieldValue = field.get(value);

	                // Check if the field has the @UpperCase annotation
	                if (field.isAnnotationPresent(UpperCase.class) && fieldValue instanceof String) {
	                    gen.writeStringField(field.getName(), ((String) fieldValue).toUpperCase());
	                } else {
	                    gen.writeObjectField(field.getName(), fieldValue);
	                }
	            } catch (IllegalAccessException e) {
	                e.printStackTrace();
	            }
	        }
	        
	        gen.writeEndObject();
	    }
		
	}
