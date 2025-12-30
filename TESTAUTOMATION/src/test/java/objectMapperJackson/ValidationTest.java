package objectMapperJackson;

import java.util.Set;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

public class ValidationTest {

	public static void main(String[] args) throws JsonMappingException, JsonProcessingException {
		
        String jsonString = "{\r\n"
        		+ "    \"status\": \"success\",\r\n"
        		+ "    \"message\": \"Success\",\r\n"
        		+ "    \"data\": [\r\n"
        		+ "        {\r\n"
        		+ "            \"offerId\": 13,\r\n"
        		+ "            \"offerName\": \"KJKHHHJHJHKJKHHHJHJHJHJHJNJBNKNKNKNKNKNJKHNJKBJBJBJNJMNJMBJMJHJHJNJBNKNKNKNKNKNJKHNJKBJBJBJNJMNJMBJM\"\r\n"
        		+ "        }\r\n"
        		+ "\r\n"
        		+ "          ]\r\n"
        		+ "}";

		
		ObjectMapper mapper = new ObjectMapper();
		OfferParentModel r = mapper.readValue(jsonString, OfferParentModel.class);

		// Validate the deserialized object
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		Validator validator = factory.getValidator();
		Set<ConstraintViolation<OfferParentModel>> violations = validator.validate(r);

		// Check for validation errors
		if (violations.isEmpty()) {
			System.out.println("Response is valid.");
		} else {
			for (ConstraintViolation<OfferParentModel> violation : violations) {
				System.err.println("Validation error: " + violation.getMessage());
			}
		}

	}

}
