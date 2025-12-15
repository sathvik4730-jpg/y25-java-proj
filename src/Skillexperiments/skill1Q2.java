package Skillexperiments;
import java.util.Scanner;

public class skill1Q2 {

	public static void main(String[] args) {
	

		
		        Scanner sc = new Scanner(System.in);

		        // Input
		        System.out.println("=== BMI Calculator ===");
		        System.out.print("Enter your weight (kg): ");
		        double weight = sc.nextDouble();
		        System.out.print("Enter your height (m): ");
		        double height = sc.nextDouble();

		        // Compute BMI
		        double bmi = weight / (height * height);

		        // Output
		        System.out.printf("Your BMI is: %.2f%n", bmi);

		        // BMI Category
		        if (bmi < 18.5) {
		            System.out.println("Category: Underweight");
		        } else if (bmi < 24.9) {
		            System.out.println("Category: Normal weight");
		        } else if (bmi < 29.9) {
		            System.out.println("Category: Overweight");
		        } else {
		            System.out.println("Category: Obese");
		        }

		        sc.close();
		    
		

	}

}
