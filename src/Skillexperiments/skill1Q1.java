package Skillexperiments;
import java.util.Scanner;
public class skill1Q1 {

	public static void main(String[] args) {
		

		
		        Scanner sc = new Scanner(System.in);

		        // GST & Discount Calculator
		        System.out.println("=== GST & Discount Price Calculator ===");
		        System.out.print("Enter Cost Price: ");
		        double cost = sc.nextDouble();
		        System.out.print("Enter Discount %: ");
		        double discount = sc.nextDouble();
		        System.out.print("Enter GST %: ");
		        double gst = sc.nextDouble();

		        double discountedPrice = cost - (discount / 100) * cost;
		        double finalPrice = discountedPrice + (gst / 100) * discountedPrice;
		        System.out.println("Final Price after Discount & GST = " + finalPrice);

		        // BMI Calculator
		        System.out.println("\n=== BMI Calculator ===");
		        System.out.print("Enter Weight (kg): ");
		        double weight = sc.nextDouble();
		        System.out.print("Enter Height (m): ");
		        double height = sc.nextDouble();

		        double bmi = weight / (height * height);
		        System.out.println("Your BMI is: " + bmi);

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