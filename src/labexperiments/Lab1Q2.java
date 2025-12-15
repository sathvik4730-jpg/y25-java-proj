package labexperiments;
import java.util.Scanner;
public class Lab1Q2 
{
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("=== Unit Converter ===");
	        System.out.println("1. Centimeters to Meters");
	        System.out.println("2. Kilograms to Grams");
	        System.out.println("3. Meters to Kilometers");
	        System.out.println("4. Grams to Kilograms");
	        System.out.print("Choose an option (1-4): ");
	        int choice = sc.nextInt();

	        switch (choice) {
	            case 1:
	                System.out.print("Enter value in centimeters: ");
	                double cm = sc.nextDouble();
	                double meters = cm / 100;
	                System.out.println("Result: " + meters + " meters");
	                break;

	            case 2:
	                System.out.print("Enter value in kilograms: ");
	                double kg = sc.nextDouble();
	                double grams = kg * 1000;
	                System.out.println("Result: " + grams + " grams");
	                break;

	            case 3:
	                System.out.print("Enter value in meters: ");
	                double m = sc.nextDouble();
	                double km = m / 1000;
	                System.out.println("Result: " + km + " kilometers");
	                break;

	            case 4:
	                System.out.print("Enter value in grams: ");
	                double g = sc.nextDouble();
	                double kilogram = g / 1000;
	                System.out.println("Result: " + kilogram + " kilograms");
	                break;

	            default:
	                System.out.println("Invalid choice!");
	        }

	        sc.close();
	    }
	}



