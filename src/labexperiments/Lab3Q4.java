package labexperiments;
import java.util.Scanner;
public class Lab3Q4 
{
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Outer loop (can be used to test multiple numbers)
	        System.out.print("How many numbers do you want to check? ");
	        int count = sc.nextInt();

	        while (count > 0) {

	            System.out.print("\nEnter a number: ");
	            int num = sc.nextInt();
	            int original = num;
	            int reversed = 0;

	            // Inner loop → reverse the number
	            while (num != 0) {
	                int digit = num % 10;
	                reversed = reversed * 10 + digit;
	                num /= 10;
	            }

	            System.out.println("Reversed Number: " + reversed);

	            // Check palindrome
	            if (original == reversed) {
	                System.out.println(original + " is a Palindrome.");
	            } else {
	                System.out.println(original + " is NOT a Palindrome.");
	            }

	            count--; // decrease outer loop counter
	        }

	        sc.close();
	    }


}
