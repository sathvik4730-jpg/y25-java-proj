package Skillexperiments;
import java.util.Scanner;


public class SKILL5Q2 {

	public static void main(String[] args) {
		

		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter matrix size (n x n): ");
		        int n = sc.nextInt();
		        int[][] matrix = new int[n][n];

		        System.out.println("Enter matrix elements:");
		        for (int i = 0; i < n; i++) {
		            for (int j = 0; j < n; j++) {
		                matrix[i][j] = sc.nextInt();
		            }
		        }

		        int sumDiag1 = 0, sumDiag2 = 0;
		        for (int i = 0; i < n; i++) {
		            sumDiag1 += matrix[i][i];
		            sumDiag2 += matrix[i][n - i - 1];
		        }

		        boolean magic = (sumDiag1 == sumDiag2);

		        for (int i = 0; i < n && magic; i++) {
		            int rowSum = 0, colSum = 0;
		            for (int j = 0; j < n; j++) {
		                rowSum += matrix[i][j];
		                colSum += matrix[j][i];
		            }
		            if (rowSum != sumDiag1 || colSum != sumDiag1) {
		                magic = false;
		                break;
		            }
		        }

		        if (magic) {
		            System.out.println("The matrix is a Magic Square.");
		        } else {
		            System.out.println("The matrix is NOT a Magic Square.");
		        }

		       
		    
		
	}

}