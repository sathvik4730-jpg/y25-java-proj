package Skillexperiments;
import java.util.Scanner;
public class Skill6q3 {


	public class SingleNonRepeatingElement {

	    // Method to find the element that appears only once using XOR
	    public static int findSingle(int[] arr) {
	        int xor = 0;
	        for (int num : arr) {
	            xor ^= num;   // XOR cancels out pairs
	        }
	        return xor;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter size of array: ");
	        int n = sc.nextInt();

	        int[] arr = new int[n];
	        System.out.println("Enter array elements (pairs + one unique):");
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        int result = findSingle(arr);
	        System.out.println("Single non-repeating element: " + result);

	        sc.close();
	    }
	}

}