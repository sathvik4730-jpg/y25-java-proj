package Skillexperiments;
import java.io.*;
public class Skill9q3 {
	

	
	    public static void main(String[] args) {
	        int sum = 0;

	        try (BufferedReader br = new BufferedReader(new FileReader("data.csv"))) {
	            String line = br.readLine(); // skip header

	            while ((line = br.readLine()) != null) {
	                String[] parts = line.split(",");
	                sum += Integer.parseInt(parts[1]);
	            }

	            System.out.println("Sum of Marks = " + sum);

	        } catch (Exception e) {
	            System.out.println("Error reading CSV file.");
	        }
	    }
}