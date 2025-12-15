package labexperiments;
import java.util.Scanner;
public class lab2Q1
{
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a three-digit number: ");
	        int num = sc.nextInt();

	        int reversed = 0;
	        int original = num;

	        while (num != 0) {
	            int digit = num % 10;      // get last digit
	            reversed = reversed * 10 + digit; // build reversed number
	            num /= 10;                 // remove last digit
	        }

	        System.out.println("Original number: " + original);
	        System.out.println("Reversed number: " + reversed);

	        sc.close();
	    }
	}



