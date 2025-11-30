package test;

public class ArrayDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Create an array of integers
		int[] numbers = {1, 2, 3, 4, 5};
		// Print the elements of the array
		System.out.println("Elements of the array:");
		for (int i = 0; i < numbers.length; i++) {
			System.out.print(numbers[i] + " ");
		}
		System.out.println();
		// Create an array of strings
		String[] fruits = {"Apple", "Banana", "Cherry"};
		// Print the elements of the array
		System.out.println("Elements of the string array:");
		for (int i = 0; i < fruits.length; i++) {
			System.out.print(fruits[i] + " ");
		}
		System.out.println();
		// Create a 2D array
		int[][] matrix = {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		};
		// Print the elements of the 2D array
		System.out.println("Elements of the 2D array:");
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}
		// Create an array of objects
		Object[] mixedArray = {1, "Hello", 3.14, true};
		// Print the elements of the object array
		System.out.println("Elements of the object array:");
		for (int i = 0; i < mixedArray.length; i++) {
			System.out.print(mixedArray[i] + " ");
		}
		System.out.println();	
		
		

	}

}
