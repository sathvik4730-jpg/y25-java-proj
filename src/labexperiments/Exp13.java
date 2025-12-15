package labexperiments;

public class Exp13 {
	
	    public static int bubbleSort(int[] arr) {
	        int n = arr.length;
	        int swapCount = 0;

	        for (int i = 0; i < n - 1; i++) {
	            for (int j = 0; j < n - i - 1; j++) {
	                if (arr[j] > arr[j + 1]) {
	                    // swap
	                    int temp = arr[j];
	                    arr[j] = arr[j + 1];
	                    arr[j + 1] = temp;
	                    swapCount++;
	                }
	            }
	        }
	        return swapCount;
	    }

	    public static void main(String[] args) {
	        int[] arr = {64, 34, 25, 12, 22, 11, 90};
	        int swaps = bubbleSort(arr);

	        System.out.print("Sorted Array: ");
	        for (int num : arr) {
	            System.out.print(num + " ");
	        }
	        System.out.println("\nTotal swaps: " + swaps);
	    }
	}
