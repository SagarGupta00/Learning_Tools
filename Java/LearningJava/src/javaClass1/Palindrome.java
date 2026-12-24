package javaClass1;

public class Palindrome {
	
	public static boolean isStringPalindrome (String text) {
//		String text = "racecar" ;		
		String CleanText = text.replaceAll("\\s+", "").toLowerCase();
		
		int leftpoint = 0;
		int rightpoint = CleanText.length()-1;
		
		while (leftpoint < rightpoint) {
			if (CleanText.charAt(leftpoint) != CleanText.charAt(rightpoint)) {
					return false ; }
			leftpoint ++;
			rightpoint -- ;
		}
		System.out.print(CleanText);
		return true;
		}
	
	public static void main (String args []) {
		System.out.println(" Is the String Palindrome: " + isStringPalindrome("r acec ar"));
	}

}
