package labexperiments;
import java.util.Scanner;
public class Lab3Q3 
{
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter value of N: ");
	        int n = sc.nextInt();

	        System.out.println("Prime numbers up to " + n + ":");

	        for (int num = 2; num <= n; num++) {
	            if (isPrime(num)) {
	                System.out.print(num + " ");
	            }
	        }

	        sc.close();
	    }

	    // Optimized prime checker
	    public static boolean isPrime(int num) {
	        if (num <= 1) return false;

	        for (int i = 2; i * i <= num; i++) {
	            if (num % i == 0)
	                return false;
	        }
	        return true;
	    }


}
