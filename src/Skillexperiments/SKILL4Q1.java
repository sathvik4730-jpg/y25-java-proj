package Skillexperiments;
import java.util.Scanner;
public class SKILL4Q1 {

	public static void main(String[] args) {
		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter array size: ");
		        int n = sc.nextInt();
		        int[] arr = new int[n];

		        System.out.println("Enter array elements:");
		        for (int i = 0; i < n; i++) {
		            arr[i] = sc.nextInt();
		        }

		        System.out.print("Enter target sum K: ");
		        int k = sc.nextInt();

		        System.out.println("Pairs with sum " + k + ":");
		        for (int i = 0; i < n; i++) {
		            for (int j = i + 1; j < n; j++) {
		                if (arr[i] + arr[j] == k) {
		                    System.out.println("(" + arr[i] + ", " + arr[j] + ")");
		                }
		            }
		        }

		      
	}

}