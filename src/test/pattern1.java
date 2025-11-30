package test;

public class pattern1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1 2 3 4
		// 5 6 7
		// 8 9
		// 10
		/*
		for(int i=1;i<=4;i++) {
			// Inner loop for printing numbers
			for(int j=1;j<=5-i;j++) {
				System.out.print((i-1)*4 + j + " ");
			}
			System.out.println(); // Move to the next line after each row
		}
		*/
		
		// pattern2	
		//     1
		//	  2 3
		//   4 5 6
		//  7 8 9 10
		
		int num = 1; // Starting number
		for (int i = 1; i <= 4; i++) { // Loop for each row
			// Print leading spaces
			for (int j = 1; j <= 4 - i; j++) {
				System.out.print(" ");
			}
			// Print numbers in the row
			for (int j = 1; j <= i; j++) {
				System.out.print(num + " ");
				num++; // Increment the number for the next position
			}
			System.out.println(); // Move to the next line after each row
		}

	}

}
