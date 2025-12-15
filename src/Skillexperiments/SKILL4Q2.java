package Skillexperiments;
import java.util.Scanner;
public class SKILL4Q2 {

	public static void main(String[] args) {
		

		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter array size: ");
		        int n = sc.nextInt();
		        int[] arr = new int[n];

		        System.out.println("Enter array elements:");
		        for (int i = 0; i < n; i++) {
		            arr[i] = sc.nextInt();
		        }

		        // Reverse using single loop
		        for (int i = 0; i < n / 2; i++) {
		            int temp = arr[i];
		            arr[i] = arr[n - i - 1];
		            arr[n - i - 1] = temp;
		        }

		        System.out.println("Reversed Array:");
		        for (int num : arr) {
		            System.out.print(num + " ");
		        }

		 
	}

}