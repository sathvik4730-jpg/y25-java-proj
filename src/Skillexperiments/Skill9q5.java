package Skillexperiments;
import java.io.*;
import java.util.*;

public class Skill9q5 {
	
	public class NestedTryDemo {
	    public static void main(String[] args) throws IOException {
	        Scanner sc = new Scanner(System.in);

	        try {
	            System.out.print("Enter a number: ");
	            int num = sc.nextInt();

	            try {
	                BufferedReader br = new BufferedReader(new FileReader("input.txt"));
	                System.out.println("File Content: " + br.readLine());
	                br.close();
	            } catch (FileNotFoundException e) {
	                System.out.println("File not found.");
	            }

	        } catch (InputMismatchException e) {
	            System.out.println("Invalid number entered!");
	        }
	    }
	}
}