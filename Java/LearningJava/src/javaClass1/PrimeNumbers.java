package javaClass1;

public class PrimeNumbers {
	
	public static boolean PrimeNumber (int num) {
//		int num = 5;
		
		 if (num == 2) {
			 return true;
		 }
		 
		 if (num % 2 ==0) {
			 return false;
		 }
		
		 for (int i = 3; i*i <= num; i+=2) {
			 if (num % 2 ==0) {
			 return false;
			 }
		 }
		 System.out.print(num);
		 return true;
	}
	

	public static void main(String[] args) {
		System.out.println(": The Prime Number Result For Entered Number Is: " + PrimeNumber(7));

	}

}
