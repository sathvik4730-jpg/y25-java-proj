package labexperiments;
public class Exp20 {
	
	    public static int fibonacci(int n) {
	        if (n == 0) return 0; // base case
	        if (n == 1) return 1; // base case
	        return fibonacci(n - 1) + fibonacci(n - 2); // recursive relation
	    }

	    public static void main(String[] args) {
	        int terms = 10;
	        System.out.println("Fibonacci Series up to " + terms + " terms:");
	        for (int i = 0; i < terms; i++) {
	            System.out.print(fibonacci(i) + " ");
	        }
	    }
	}