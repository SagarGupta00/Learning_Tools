package javaClass1;

public class ArrayRemoveDuplicateandSort {

	public static void main(String[] args) {
		// Array - remove duplicate and sort result without built in function
		int [] data = {40,20,10,30,20,50,10} ;
		int [] newdata = new int[data.length] ;
		int k = 0;
		for (int i = 0; i < newdata.length; i++) {
			boolean duplicate = false;
			for (int j = 0; j < k; j++) {
				if (data[i] == newdata[j]) {
					duplicate = true;
					break;
				}
			}
			if(!duplicate) {
				newdata[k] = data[i];
				k++;
			}
		}
		for (int i = 0; i<k-1; i++) {
			for (int j=0; j<k-i-1; j++) {
				if (newdata[j]> newdata[j+1]) {
					int temp = newdata[j];
					newdata[j] = newdata[j+1];
					newdata[j+1] = temp;
				}
			}
		}
		for (int i = 0; i<k; i++) {
			System.out.println(newdata[i]);
		}
	}

}
