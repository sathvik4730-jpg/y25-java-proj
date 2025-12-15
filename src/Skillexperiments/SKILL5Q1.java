package Skillexperiments;
import java.util.Scanner;
public class SKILL5Q1 {

	public static void main(String[] args) {
		

		
		Scanner sc  = new Scanner(System.in);
		
		        System.out.print("Enter matrix size (n x n): ");
		        int n = sc.nextInt();
		        int[][] matrix = new int[n][n];

		        System.out.println("Enter matrix elements:");
		        for (int i = 0; i < n; i++) {
		            for (int j = 0; j < n; j++) {
		                matrix[i][j] = sc.nextInt();
		            }
		        }

		        // Row sums
		        int maxRowSum = Integer.MIN_VALUE;
		        int rowIndex = -1;
		        for (int i = 0; i < n; i++) {
		            int sum = 0;
		            for (int j = 0; j < n; j++) sum += matrix[i][j];
		            if (sum > maxRowSum) {
		                maxRowSum = sum;
		                rowIndex = i;
		            }
		        }

		        // Column sums
		        int maxColSum = Integer.MIN_VALUE;
		        int colIndex = -1;
		        for (int j = 0; j < n; j++) {
		            int sum = 0;
		            for (int i = 0; i < n; i++) sum += matrix[i][j];
		            if (sum > maxColSum) {
		                maxColSum = sum;
		                colIndex = j;
		            }
		        }

		        System.out.println("Row " + rowIndex + " has largest sum = " + maxRowSum);
		        System.out.println("Column " + colIndex + " has largest sum = " + maxColSum);

	
	}

}