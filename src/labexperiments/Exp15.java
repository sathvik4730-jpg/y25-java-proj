package labexperiments;
public class Exp15 {
	
	    public static void main(String[] args) {
	        int[][] matrix = {
	            {1, 2, 3},
	            {4, 5, 6},
	            {7, 8, 9}
	        };
	        int n = matrix.length;

	        System.out.println("Upper Triangular Elements:");
	        for (int i = 0; i < n; i++) {
	            for (int j = i; j < n; j++) {
	                System.out.print(matrix[i][j] + " ");
	            }
	        }

	        System.out.println("\nLower Triangular Elements:");
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j <= i; j++) {
	                System.out.print(matrix[i][j] + " ");
	            }
	        }
	    }
	}