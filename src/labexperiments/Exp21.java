package labexperiments;
public class Exp21 {
	
	    public static int sumOfDigits(int n) {
	        if (n == 0) {
	            return 0; // base case
	        }
	        return (n % 10) + sumOfDigits(n / 10); // recursive call
	    }

	    public static void main(String[] args) {
	        int num = 12345;
	        System.out.println("Sum of digits of " + num + " = " + sumOfDigits(num));
	    }
	}