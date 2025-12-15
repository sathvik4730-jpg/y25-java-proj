package labexperiments;
public class Exp22 {
	
	    public static int power(int x, int n) {
	        if (n == 0) {
	            return 1; // base case
	        }
	        return x * power(x, n - 1); // recursive call
	    }

	    public static void main(String[] args) {
	        int x = 2, n = 5;
	        System.out.println(x + "^" + n + " = " + power(x, n));
	    }
	}