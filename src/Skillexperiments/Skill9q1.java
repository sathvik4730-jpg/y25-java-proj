package Skillexperiments;
import java.io.*;
import java.util.*;

public class Skill9q1 {
	

	
	    public static void main(String[] args) {
	        try {
	            Scanner sc = new Scanner(new File("numbers.txt"));
	            int sum = 0, count = 0;

	            while (sc.hasNextInt()) {
	                sum += sc.nextInt();
	                count++;
	            }

	            double avg = (count > 0) ? (double) sum / count : 0;
	            System.out.println("Average = " + avg);

	        } catch (Exception e) {
	            System.out.println("Error reading file.");
	        }
	    }
}