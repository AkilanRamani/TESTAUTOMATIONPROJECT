package screenshotdemo;

import java.util.regex.Pattern;

public class StringSplitPattern {

	public static void main(String[] args) {
		String originalText = "Showing 1 to 10 of 410 (41 Pages)";
		System.out.println(originalText);
		String[] texts = originalText.split(Pattern.quote("("));
		System.out.println(texts[0]);
		String a[] = texts[1].split(" ");
		System.out.println(a[0].trim());
		int pageCount = Integer.parseInt(a[0].trim());
		System.out.println(pageCount);

	}

}
