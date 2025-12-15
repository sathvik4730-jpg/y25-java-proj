package Skillexperiments;
import java.io.*;
public class Skill9q2 {
	

	
	    public static void main(String[] args) {
	        String[][] employees = {
	            {"Ravi", "50000"},
	            {"Meena", "65000"},
	            {"Raj", "40000"}
	        };

	        try {
	            PrintWriter pw = new PrintWriter("salary_report.txt");

	            for (String[] emp : employees) {
	                String name = emp[0];
	                double salary = Double.parseDouble(emp[1]);
	                double tax = salary * 0.10;
	                double net = salary - tax;

	                pw.println(name + " | Salary: " + salary +
	                           " | Tax: " + tax + " | Net Pay: " + net);
	            }

	            pw.close();
	            System.out.println("Report Written Successfully!");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}