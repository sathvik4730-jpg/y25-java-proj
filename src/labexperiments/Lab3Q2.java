package labexperiments;
import java.util.Scanner;
public class Lab3Q2 
{
	public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();

	        boolean isPrime = true;

	        if (num <= 1) {
	            isPrime = false;  // 0, 1, and negative numbers are not prime
	        } else {
	            for (int i = 2; i * i <= num; i++) {
	                if (num % i == 0) {
	                    isPrime = false;
	                    break;
	                }
	            }
	        }

	        if (isPrime) {
	            System.out.println(num + " is a Prime Number.");
	        } else {
	            System.out.println(num + " is NOT a Prime Number.");
	        }

	        sc.close();
	    }


}
