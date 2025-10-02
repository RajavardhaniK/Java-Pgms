package spiderNotes;

import java.util.Scanner;

public class ReverseArray {
	
//	
//	Enter the number of elements: 5
//	Enter the elements of the array:
//	10 20 30 40 50
//
//	Array in Reverse Order:
//	50 40 30 20 10
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the number of elements: ");
		int num = sc.nextInt();

		int[] arr = new int[num];

		System.out.println("Enter the elements of the array:");
		for (int i = 0; i < num; i++) {
			arr[i] = sc.nextInt();
		}

		System.out.println("Array in Reverse Order:");
		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}
	}
}
