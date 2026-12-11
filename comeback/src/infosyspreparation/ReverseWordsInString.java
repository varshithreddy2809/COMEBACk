package infosyspreparation;

import java.util.Arrays;

public class ReverseWordsInString {

	public static void main(String[] args) {
		String str ="  hello world  ";
		String reversed =reverse(str);
		System.out.println(reversed);
	}
	public static String reverse(String str) {
		
		String [] words = str.trim().split("\\s+");
		int left = 0;
		int right = words.length-1;
		
		while(left<right) {
			String temp = words[left];
			words[left] = words[right];
			words[right] =temp;
			
			left++;
			right--;
			
		}
		String str2 ="";
		for(int i =0;i<words.length;i++) {
			str2 =str2+  words[i]+ " ";
		}
		
		return str2.trim();
	}

}
