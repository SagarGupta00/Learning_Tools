package javaClass1;

public class StringMethods {
	
	
	public static String ReverseString (String text) {
//		String text = "Reverse";
		StringBuilder Newtext = new StringBuilder();
		for (int i = text.length()-1; i >=0; i--) {
			Newtext.append(text.charAt(i));
		}
		return Newtext.toString();
	}
	
	public static String ProperString(String text) {
//		String text = "WeLComE";
		String NewText = text.substring(0,1).toUpperCase() + text.substring(1).toLowerCase();
		return NewText;
	}
	
	
	public static void main(String[] args){
	    System.out.println("The Proper String Is: " + ProperString("WeLComE"));
	    System.out.println("Reversed : " + ReverseString("WELCOME")); // muineleS
	}

}

