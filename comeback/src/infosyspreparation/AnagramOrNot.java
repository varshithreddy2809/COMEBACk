package infosyspreparation;

import java.util.Arrays;

public class AnagramOrNot {

	public static boolean isAnagram(String s1,String s2) {
		
		String s3= s1.toLowerCase();
		String s4 = s2.toLowerCase();
		char [] c1 = new char[s1.length()];
		char [] c2 = new char[s2.length()];
		c1 = s3.toCharArray();
		c2=  s4.toCharArray();
		 Arrays.sort(c1);
		 Arrays.sort(c2);
	   if(s1.length() != s2.length()) {
		return false;
	 }else {
		 for(int i = 0;i<c2.length;i++) {
			 if(c1[i]!=c2[i]) {
				 return false;
			 }
		 }
	 }
	   
	   
	return true;
}

	public static void main(String[] args) {
		String s1 = "anagram";
		String s2 = "nagaram";

		Boolean Status = isAnagram(s1, s2);
		if (Status) {
			System.out.println(" Yes");

		} else {
			System.out.println("No");
		}
	}

}
