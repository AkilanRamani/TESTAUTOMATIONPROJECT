package tests;

public class IndexOfTest {

	public static void main(String[] args) {
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/";
        String substring = "/rest";
        
        
        // Find the index of the substring in the URL
        int index = findSubstringIndex(url, substring);
        
        if (index != -1) { // 35!=-1
            System.out.println("The index of \"" + substring + "\" is: " + index);
        } else {
            System.out.println("\"" + substring + "\" not found in the URL.");
        }
    }

    public static int findSubstringIndex(String url, String substring) {
        return url.indexOf(substring);
    }

	}

