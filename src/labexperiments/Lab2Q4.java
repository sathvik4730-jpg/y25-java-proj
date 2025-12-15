package labexperiments;
import java.util.Scanner;
public class Lab2Q4 
{
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter the value of N: ");
	        int n = sc.nextInt();

	        int sum = 0;

	        System.out.println("First " + n + " natural numbers:");

	        for (int i = 1; i <= n; i++) {
	            System.out.println(i);
	            sum += i;
	        }

	        System.out.println("Sum of first " + n + " natural numbers = " + sum);

	        sc.close();
	    }
	}



