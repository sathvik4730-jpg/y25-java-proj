package Skillexperiments;
import java.util.Scanner;
public class SKILL3Q2 {

	public static void main(String[] args) {
		

		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter number of rows: ");
		        int rows = sc.nextInt();

		        System.out.println("\nNumber Triangle:");
		        for (int i = 1; i <= rows; i++) {
		            for (int j = 1; j <= i; j++) {
		                System.out.print(j + " ");
		            }
		            System.out.println();
		        }

		        System.out.println("\nStar Triangle:");
		        for (int i = 1; i <= rows; i++) {
		            for (int j = 1; j <= i; j++) {
		                System.out.print("* ");
		            }
		            System.out.println();
		        }

		        sc.close();
		    }
		}