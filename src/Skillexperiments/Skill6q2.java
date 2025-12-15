package Skillexperiments;
import java.util.Scanner;
public class Skill6q2 {
	

	public class CountSetBits {

	   
	    public static int countSetBits(int n) {
	        int count = 0;
	        while (n > 0) {
	            n = n & (n - 1);  // removes the lowest set bit
	            count++;
	        }
	        return count;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();

	        System.out.println("Number of set bits in " + num + " = " + countSetBits(num));

	        sc.close();
	    }
	}

}