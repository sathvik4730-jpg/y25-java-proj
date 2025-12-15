package Skillexperiments;
import java.util.*;

public class Skill6q4 {
	
	public class GenerateSubsetsBitmask {

	    // Method to generate all subsets using bitmasking
	    public static void generateSubsets(int[] arr) {
	        int n = arr.length;
	        int total = 1 << n;  // 2^n subsets

	        for (int mask = 0; mask < total; mask++) {
	            System.out.print("{ ");
	            for (int i = 0; i < n; i++) {

	                // If i-th bit of mask is set → include arr[i]
	                if ((mask & (1 << i)) != 0) {
	                    System.out.print(arr[i] + " ");
	                }
	            }
	            System.out.println("}");
	        }
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter size of set: ");
	        int n = sc.nextInt();

	        int[] arr = new int[n];
	        System.out.println("Enter elements of set:");
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        System.out.println("\nAll subsets:");
	        generateSubsets(arr);

	        sc.close();
	    }
	}

}