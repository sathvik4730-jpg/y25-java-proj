package labexperiments;
public class Exp16 {
	
	    public static void main(String[] args) {
	        int[][] matrix = {
	            {1, 2, 3, 4},
	            {5, 6, 7, 8},
	            {9, 10, 11, 12},
	            {13, 14, 15, 16}
	        };
	        int n = matrix.length;
	        int sum = 0;

	        // Boundary elements
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                if (i == 0 || i == n - 1 || j == 0 || j == n - 1) {
	                    sum += matrix[i][j];
	                }
	            }
	        }

	        // Diagonal elements
	        for (int i = 0; i < n; i++) {
	            sum += matrix[i][i];           // main diagonal
	            sum += matrix[i][n - i - 1];   // secondary diagonal
	        }

	        // Avoid double counting corners (they belong to both boundary and diagonals)
	        sum -= matrix[0][0] + matrix[0][n - 1] + matrix[n - 1][0] + matrix[n - 1][n - 1];

	        System.out.println("Combined Boundary + Diagonal Sum = " + sum);
	    }
	}
