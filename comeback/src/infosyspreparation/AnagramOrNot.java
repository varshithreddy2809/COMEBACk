package infosyspreparation;

import java.util.Arrays;

public class AnagramOrNot {

	public static boolean isAnagram(String s1,String s2) {
		
		String s3= s1.toLowerCase();
		String s4 = s1.toLowerCase();
		char [] c1 = new char[s1.length()];
		char [] c2 = new char[s2.length()];
		c1 = s3.toCharArray();
		c2=  s4.toCharArray();
		c1 = Arrays.sort();
	if(s1.length() == s2.length()) {
		return true;
	}
	return false;
}

	public static void main(String[] args) {
		String s1 = "nat";
		String s2 = "tan";

		Boolean Status = isAnagram(s1,s2);
		
	}

}
