package javaClass1;

public class PatternsPrinting {

	public static void squarepattern() {
		for (int j = 0; j < 5; j++) {
			for (int i = 0; i < 5; i++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	public static void SquarePatternOfNumbers() {
		for (int i = 0; i<5; i++) {
			for (int j=0; j<5; j++) {
				System.out.print(i+1);
			}
			System.out.println();
		}
	}

	public static void BorderOnlyPattern() {
		int n = 10;
		for (int i =0; i<n; i++) {
			for (int j = 0; j<n; j++) {
				if(i == 0 || i == n-1 || j==0 || j==n-1) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public static void main(String... args) {
//		squarepattern();
//		SquarePatternOfNumbers() ;
		BorderOnlyPattern();
	}
}