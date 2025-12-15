package labexperiments;

public class Exp11 {
	
	    public static int linearSearch(int[] arr, int key) {
	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] == key) {
	                return i; // found
	            }
	        }
	        return -1; // not found
	    }

	    public static void main(String[] args) {
	        int[] arr = {10, 20, 30, 40, 50};
	        int key = 40;
	        int result = linearSearch(arr, key);

	        if (result != -1)
	            System.out.println("Element found at index: " + result);
	        else
	            System.out.println("Element not found");
	    }
	}