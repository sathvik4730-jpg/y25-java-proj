package Skillexperiments;
import java.util.Scanner;
public class Skill3Q1 {

	public static void main(String[] args) {
		

		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter N: ");
		        int n = sc.nextInt();

		        int sum = 0;
		        for (int i = 1; i <= n; i++) {
		            sum += i * i;
		        }

		        System.out.println("Sum of series 1² + 2² + ... + " + n + "² = " + sum);

		        sc.close();
		    }
		}