package Skillexperiments;
import java.util.*;
public class Skill6q5 {
	

	public class TowerOfHanoi {

	    public static void solveHanoi(int n, char source, char auxiliary, char destination) {
	        if (n == 1) {
	            System.out.println("Move disk 1 from " + source + " to " + destination);
	            return;
	        }

	        // Step 1: Move n-1 disks from source → auxiliary
	        solveHanoi(n - 1, source, destination, auxiliary);

	        // Step 2: Move largest disk from source → destination
	        System.out.println("Move disk " + n + " from " + source + " to " + destination);

	        // Step 3: Move n-1 disks from auxiliary → destination
	        solveHanoi(n - 1, auxiliary, source, destination);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter number of disks: ");
	        int n = sc.nextInt();

	        System.out.println("\nSteps to solve Tower of Hanoi:");
	        solveHanoi(n, 'A', 'B', 'C');

	        System.out.println("\nTotal moves = " + ((int)Math.pow(2, n) - 1));
	    }
	}


}