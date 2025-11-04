package spiderNotes;


	// Program to find the 3rd largest element in the array
//after sorting : 10
//after sorting : 20
//after sorting : 30
//after sorting : 40
//after sorting : 50
//after sorting : 70
//after sorting : 80
//after sorting : 90
//3rd Largest Element: 70
	public class ThirdLargestElement {

	    public static int getThirdLargest(int[] arr, int length) {
	        int temp;

	        // Sorting the array in ascending order
	        for (int i = 0; i < length; i++) {
	            for (int j = i + 1; j < length; j++) {
	                if (arr[i] > arr[j]) {
	                    temp = arr[i];
	                    arr[i] = arr[j];
	                    arr[j] = temp;
	                }
	            }
	        }
	        
	        for (int i : arr) {
				System.out.println("after sorting : " + i );
			}
	       

	        // Returning the 3rd largest element
	        return arr[length - 3];
	    }

	    public static void main(String[] args) {
	        int[] arr = {90, 20, 30, 10, 50, 40, 70, 80};
	        int length = arr.length;
	        System.out.println("Array length is " + length);

	        System.out.println("3rd Largest Element: " + getThirdLargest(arr, length));
	    }
	}



