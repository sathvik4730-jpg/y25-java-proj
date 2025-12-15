package Skillexperiments;

import java.util.Scanner;

public class Skill6Q1 {
	
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter matrix size (n x n): ");
	        int n = sc.nextInt();

	        int[][] a = new int[n][n];

	        System.out.println("Enter matrix elements:");
	        for (int i = 0; i < n; i++)
	            for (int j = 0; j < n; j++)
	                a[i][j] = sc.nextInt();

	        int maxRowSum = Integer.MIN_VALUE;
	        int maxRowIndex = 0;

	        int maxColSum = Integer.MIN_VALUE;
	        int maxColIndex = 0;

	        // Row Sum
	        for (int i = 0; i < n; i++) {
	            int sum = 0;
	            for (int j = 0; j < n; j++)
	                sum += a[i][j];

	            if (sum > maxRowSum) {
	                maxRowSum = sum;
	                maxRowIndex = i;
	            }
	        }
	// Column Sum
	        for (int j = 0; j < n; j++) {
	            int sum = 0;
	            for (int i = 0; i < n; i++)
	                sum += a[i][j];

	            if (sum > maxColSum) {
	                maxColSum = sum;
	                maxColIndex = j;
	            }
	        }

	        System.out.println("Largest Row Sum = " + maxRowSum + " at Row " + maxRowIndex);
	        System.out.println("Largest Column Sum = " + maxColSum + " at Column " + maxColIndex);

	        sc.close();
	    }
	}