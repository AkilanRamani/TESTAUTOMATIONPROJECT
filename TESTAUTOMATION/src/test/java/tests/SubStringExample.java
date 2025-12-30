package tests;

public class SubStringExample {
	
	public static void main(String[] args) {
        String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/";
        System.out.println(url.length());

        // Define the end index to exclude
        int endIndex = 90;

        // Get the substring up to but not including the end index
        String result = getSubstringExcludingEndIndex(url, endIndex);

        System.out.println("Substring excluding end index " + endIndex + ": " + result);
    }

    public static String getSubstringExcludingEndIndex(String url, int endIndex) {
        if (endIndex > url.length()) { //35>47
            endIndex = url.length(); // 47
        }
        return url.substring(0, endIndex);
    }

}
