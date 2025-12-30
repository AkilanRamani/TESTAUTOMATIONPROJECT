package tests;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class EncodeTest {

	public static void main(String[] args) throws UnsupportedEncodingException {
		String isMapped = "TEst akilan";
		 String encodedIsMapped = URLEncoder.encode(isMapped, StandardCharsets.UTF_8.toString());
		 String decodedIsMapped = URLDecoder.decode(encodedIsMapped, StandardCharsets.UTF_8.toString());
		 System.out.println(encodedIsMapped);
		 System.out.println(decodedIsMapped);
		 

	}

}
