package spiderNotes;

import java.util.Arrays;
import java.util.Collections;

public class ArraySort {
//	Before Sorting:
//		one
//		two
//		three
//		four
//
//		After Sorting in Ascending Order:
//		four
//		one
//		three
//		two
//
//		After Sorting in Descending Order:
//		two
//		three
//		one
//		four
	
	
    public static void main(String[] args) {
        String[] str_arr = { "one", "two", "three", "four" };

        System.out.println("Before Sorting:");
        for (String s : str_arr) {
            System.out.println(s);
        }

        // Ascending Order
        Arrays.sort(str_arr);
        System.out.println("\nAfter Sorting in Ascending Order:");
        for (String s : str_arr) {
            System.out.println(s);
        }

        // Descending Order
        Arrays.sort(str_arr, Collections.reverseOrder());
        System.out.println("\nAfter Sorting in Descending Order:");
        for (String s : str_arr) {
            System.out.println(s);
        }
    }
}

