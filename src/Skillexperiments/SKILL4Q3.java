package Skillexperiments;
import java.util.Scanner;
import java.util.Arrays;
public class SKILL4Q3 {

	public static void main(String[] args) {
		

		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter number of students: ");
		        int n = sc.nextInt();
		        int[] marks = new int[n];

		        System.out.println("Enter marks of students:");
		        int sum = 0;
		        for (int i = 0; i < n; i++) {
		            marks[i] = sc.nextInt();
		            sum += marks[i];
		        }

		        double average = (double) sum / n;
		        System.out.println("Average Marks = " + average);

		        // Sort in descending order
		        Arrays.sort(marks);
		        System.out.println("Top 3 Marks:");
		        for (int i = n - 1; i >= Math.max(n - 3, 0); i--) {
		            System.out.println(marks[i]);
		        }

		       

	}

}