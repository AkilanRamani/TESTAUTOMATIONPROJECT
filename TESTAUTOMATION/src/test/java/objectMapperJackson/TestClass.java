package objectMapperJackson;

import java.io.File;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.fge.jsonschema.core.report.ProcessingReport;
import com.github.fge.jsonschema.main.JsonSchema;
import com.github.fge.jsonschema.main.JsonSchemaFactory;

public class TestClass {

	public static void main(String[] args) {
	   try {
           // Load JSON Schema
           ObjectMapper mapper = new ObjectMapper();
           File f = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\objectMapperJackson\\schema.json");
           JsonNode schemaNode = mapper.readTree(f);
           JsonSchemaFactory factory = JsonSchemaFactory.byDefault();
           JsonSchema schema = factory.getJsonSchema(schemaNode);

           // Load JSON to validate
           JsonNode jsonNode = mapper.readTree("{ \"status\": \"success\", \"message\": \"Success\", \"data\": { \"familyId\": 1, \"familyName\": \"Bill Offer - Disc %\", \"offerName\": \"srnithi\", \"offerId\": 72, \"familyDesc\": \"Purchase a range of bill amount and get N % offer on Bill amount\", \"applyClaim\": 0, \"familyType\": \"Bill_Disc %\", \"familyOn\": \"\", \"applySpan\": 1, \"productPackType\": 1, \"offerPackType\": 1, \"itemUomWiseOffer\": 0, \"offerOnEachItem\": 2, \"offerOnMrp\": 0, \"batchWiseOffer\": 0, \"blockSalesReturn\": 0, \"allowMaxQuantity\": 0, \"verticalName\": \"SUPER MARKET\", \"childOfferName\": \"\", \"parentOfferName\": \"srnithi\", \"schemeType\": 1, \"offerNature\": 1, \"offerValue\": 0.0, \"smsDesc\": \"test\", \"offerTypeId\": 1, \"parentOfferId\": 0, \"isParent\": 1, \"outletId\": 0 } }");

           // Validate JSON
           ProcessingReport report = schema.validate(jsonNode);

           // Check for validation success
           if (report.isSuccess()) {
               System.out.println("JSON is valid.");
           } else {
               System.out.println("JSON is invalid: " + report);
           }
       } catch (Exception e) {
           e.printStackTrace();
       }

}
}