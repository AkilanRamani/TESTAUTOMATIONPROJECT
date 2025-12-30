package tests;

import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;

public class FormEncoderUTF8 {

	public static void main(String[] args) throws IOException {

		String productType = "1";
		String type = "S";
		String base = "0";
		String groupCode = "";
		String bulkType = "";
		String spBasedOn = "0";
		String applyFor = "0";
		String refOutlet = "";
		String refArea = "";
		String catCode = "";
		String catValueCode = "";
		String itemCode = "29";
		String isChildItems = "true";
		String hstock = "true";
		String catName = "";

		// Construct form data string
		StringBuilder formDataBuilder = new StringBuilder();
		formDataBuilder.append("productType=").append(URLEncoder.encode(productType, "UTF-8"));
		formDataBuilder.append("&type=").append(URLEncoder.encode(type, "UTF-8"));
		formDataBuilder.append("&base=").append(URLEncoder.encode(base, "UTF-8"));
		formDataBuilder.append("&groupCode=").append(URLEncoder.encode(groupCode, "UTF-8"));
		formDataBuilder.append("&bulkType=").append(URLEncoder.encode(bulkType, "UTF-8"));
		formDataBuilder.append("&spBasedOn=").append(URLEncoder.encode(spBasedOn, "UTF-8"));
		formDataBuilder.append("&applyFor=").append(URLEncoder.encode(applyFor, "UTF-8"));
		formDataBuilder.append("&refOutlet=").append(URLEncoder.encode(refOutlet, "UTF-8"));
		formDataBuilder.append("&refArea=").append(URLEncoder.encode(refArea, "UTF-8"));
		formDataBuilder.append("&catCode=").append(URLEncoder.encode(catCode, "UTF-8"));
		formDataBuilder.append("&catValueCode=").append(URLEncoder.encode(catValueCode, "UTF-8"));
		formDataBuilder.append("&itemCode=").append(URLEncoder.encode(itemCode, "UTF-8"));
		formDataBuilder.append("&isChildItems=").append(URLEncoder.encode(isChildItems, "UTF-8"));
		formDataBuilder.append("&hstock=").append(URLEncoder.encode(hstock, "UTF-8"));
		formDataBuilder.append("&catName=").append(URLEncoder.encode(catName, "UTF-8"));
		String formData = formDataBuilder.toString();
		System.out.println(formData);
		
		String formData1 = "productType=1&type=S&base=0&groupCode=&bulkType=&spBasedOn=0&applyFor=0&refOutlet=&refArea=&catCode=&catValueCode=&itemCode=29&isChildItems=true&hstock=true&catName=";

        // Decode URL-encoded form data
        String decodedFormData = URLDecoder.decode(formData1, "UTF-8");
        System.out.println(decodedFormData);

	}
}
