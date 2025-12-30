package PerformanceTestAutomation;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static org.junit.jupiter.api.Assertions.*;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.annotations.Test;

public class PurchaseOrderDecimalValidationTest {

	private static final String BASE_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest";

	@Test
	public void testPoDecimalValidation() {
		// Step 1: Get the configuration
		JSONObject config = getPoConfiguration();
		int maxDecimal = getDecimalPositionConfig(config);
		System.out.println("Configured maximum decimal positions: " + maxDecimal);

		// Step 2: Prepare the payload
		JSONObject payload = createTestPayload();

		// Step 3: Validate decimal positions (only for cashDiscPerc and
		// purchaseDiscPerc)
		validateDecimalPositionsAndTerminateIfInvalid(payload, maxDecimal);

		// Step 4: If validation passes, send the request
		Response response = raisePurchaseOrder(payload);

		// Step 5: Verify the response
		assertEquals(200, response.getStatusCode(), "PO creation failed");
		System.out.println("PO created successfully");
		System.out.println(response.asPrettyString());
	}

	private JSONObject getPoConfiguration() {
		Response response = RestAssured.given().baseUri(BASE_URL).header("Cookie", getAuthCookie())
				.get("/purchaseEntry/config").then().extract().response();
		// System.out.println(response.asPrettyString());

		assertEquals(200, response.getStatusCode(), "Failed to get config");
		return new JSONObject(response.getBody().asString());
	}

	private int getDecimalPositionConfig(JSONObject config) {
		if (!config.has("data")) {
			fail("Missing 'data' object in the config response");
		}

		JSONObject dataObj = config.getJSONObject("data");

		// Ensure "poConfiguration" array exists inside "data"
		if (!dataObj.has("poConfiguration")) {
			fail("'poConfiguration' array not found in the config data");
		}

		JSONArray poConfigurations = dataObj.getJSONArray("poConfiguration"); // Changed from config to dataObj
		for (int i = 0; i < poConfigurations.length(); i++) {
			JSONObject configItem = poConfigurations.getJSONObject(i);
			if ("DECIMAL_POSITION".equals(configItem.getString("configName"))) {
				return configItem.getInt("configValue");
			}
		}
		fail("DECIMAL_POSITION configuration not found");
		return 0; // Won't be reached
	}

	private JSONObject createTestPayload() {
		// Create the main purchase order JSON object
		JSONObject purchaseOrder = new JSONObject();

		// Add all top-level fields
		purchaseOrder.put("buttonCaption", "Save and Send");
		purchaseOrder.put("targetOutletId", 101);
		purchaseOrder.put("shipToOutletId", 101);
		purchaseOrder.put("locationId", "1");
		purchaseOrder.put("expiryDate", "2573-03-06");
		purchaseOrder.put("poDate", "05/08/2025");
		purchaseOrder.put("deliveryDate", "2299-05-21");
		purchaseOrder.put("supplierId", "1N60000011");
		purchaseOrder.put("poRemarks", "Testing-123");
		purchaseOrder.put("poType", "All");
		purchaseOrder.put("categoryId", 92);
		purchaseOrder.put("freightCharge", 0);
		purchaseOrder.put("cashDiscPerc", 0);
		purchaseOrder.put("cashDiscAmount", 0);
		purchaseOrder.put("cessAmount", 0);
		purchaseOrder.put("cessPerc", 0);
		purchaseOrder.put("edCessAmount", 0);
		purchaseOrder.put("edCessPerc", 0);
		purchaseOrder.put("addiEdCessAmount", 0);
		purchaseOrder.put("addiEdCessPerc", 0);
		purchaseOrder.put("exciseDutyAmount", 0);
		purchaseOrder.put("exciseDutyPerc", 0);
		purchaseOrder.put("packAmount", 0);
		purchaseOrder.put("extraCessAmount", 0);
		purchaseOrder.put("poNo", "");
		purchaseOrder.put("poAmount", 1188);

		// Create item details array
		JSONArray itemDetails = new JSONArray();

		// Create and populate the item object
		JSONObject item = new JSONObject();
		item.put("cp_id", 0);
		item.put("itemCode", 891179516);
		item.put("costPrice", 99);
		item.put("uomQty", 12);
		item.put("uomType", "Unit");
		item.put("convFactor", 1);
		item.put("purchaseDiscPerc", 0);
		item.put("purchaseDiscAmount", 0);
		item.put("sellingPrice", 122);
		item.put("mrp", 999);
		item.put("freeQty", 0);
		item.put("tax", 0);
		item.put("taxAmount", 0);
		item.put("amount", 1188);
		item.put("surchargePerc", 0);
		item.put("surchargeAmount", 0);
		item.put("additionalTaxPerc", 0);
		item.put("additionalTaxAmount", 0);
		item.put("cessPerc", 0);
		item.put("cessAmount", 0);
		item.put("edCessPerc", 0);
		item.put("edCessAmount", 0);
		item.put("addiEdCessPerc", 0);
		item.put("addiEdCessAmount", 0);
		item.put("extraCessAmount", 0);
		item.put("exciseDutyPerc", 0);
		item.put("exciseDutyAmount", 0);
		item.put("packAmount", 0);
		item.put("formulaId", 0);
		item.put("combinationId", "COMBID");
		item.put("saletaxPerc", 0);
		item.put("cpFreightCharge", 0);
		item.put("orderQty", 12);
		item.put("cashDiscAmount", 0);
		item.put("margin", 0);
		item.put("netOrderRate", 1188);
		item.put("gstTaxCode", 0);

		// Add the item to itemDetails array
		itemDetails.put(item);

		// Add itemDetails to the main purchase order
		purchaseOrder.put("itemDetails", itemDetails);

		// Add empty storeAllocation array
		purchaseOrder.put("storeAllocation", new JSONArray());

		// Convert to formatted JSON string
		String jsonString = purchaseOrder.toString(4); // 4-space indentation

		// Print the JSON
		System.out.println(jsonString);

		return purchaseOrder;
	}

	private void validateDecimalPositionsAndTerminateIfInvalid(JSONObject payload, int maxDecimal) {
		// Validate cashDiscPerc
		if (payload.has("cashDiscPerc")) {
			Object value = payload.get("cashDiscPerc");
			if (value instanceof Number) {
				validateOrTerminate("cashDiscPerc", value.toString(), maxDecimal);
			}
		}

		// Validate purchaseDiscPerc in items
		if (payload.has("itemDetails")) {
			JSONArray itemDetails = payload.getJSONArray("itemDetails");
			for (int i = 0; i < itemDetails.length(); i++) {
				JSONObject item = itemDetails.getJSONObject(i);
				if (item.has("purchaseDiscPerc")) {
					Object value = item.get("purchaseDiscPerc");
					if (value instanceof Number) {
						String field = "Item " + item.getInt("itemCode") + " purchaseDiscPerc";
						validateOrTerminate(field, value.toString(), maxDecimal);
					}
				}
			}
		}
	}

	private void validateOrTerminate(String fieldName, String valueStr, int maxDecimal) {
		String[] parts = valueStr.split("\\.");
		if (parts.length > 1 && parts[1].length() > maxDecimal) {
			System.out.println(" INVALID: " + fieldName + " exceeds " + maxDecimal + " decimal positions (value: "
					+ valueStr + ")");
			fail(fieldName + " exceeds " + maxDecimal + " decimal positions");
		} else {
			System.out.println("✅ VALID: " + fieldName + " = " + valueStr);
		}
	}

	private Response raisePurchaseOrder(JSONObject payload) {
		return RestAssured.given().baseUri(BASE_URL).header("Content-Type", "application/json")
				.header("Cookie", getAuthCookie()) // Add your authentication here
				.body(payload.toString()).post("/purchase/raisePO").then().extract().response();
	}

	private String getAuthCookie() {
		return "JSESSIONID=25B184917F684BA13EF5616F69C2F2F2.jvm1; ";

	}
}
