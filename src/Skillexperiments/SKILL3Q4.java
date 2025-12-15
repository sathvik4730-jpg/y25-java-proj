package Skillexperiments;
import java.util.Scanner;
public class SKILL3Q4 {

	
		

		
		    public static int gcd(int a, int b) {
		        while (b != 0) {
		            int temp = b;
		            b = a % b;
		            a = temp;
		        }
		        return a;
		    }

		    public static int lcm(int a, int b) {
		        return (a * b) / gcd(a, b);
		    }

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter first number: ");
		        int num1 = sc.nextInt();
		        System.out.print("Enter second number: ");
		        int num2 = sc.nextInt();

		        System.out.println("GCD of " + num1 + " and " + num2 + " = " + gcd(num1, num2));
		        System.out.println("LCM of " + num1 + " and " + num2 + " = " + lcm(num1, num2));

		        sc.close();
		    }
		

	}