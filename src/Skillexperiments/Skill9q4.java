package Skillexperiments;
import java.io.*;
public class Skill9q4 {
	

	
	    public static void main(String[] args) {
	        long start = System.currentTimeMillis();

	        try {
	            FileInputStream fis = new FileInputStream("source.bin");
	            FileOutputStream fos = new FileOutputStream("copy.bin");
	            byte[] buffer = new byte[1024];
	            int bytesRead;

	            while ((bytesRead = fis.read(buffer)) != -1) {
	                fos.write(buffer, 0, bytesRead);
	            }

	            fis.close();
	            fos.close();

	            long end = System.currentTimeMillis();
	            System.out.println("Copy completed in " + (end - start) + " ms");

	        } catch (Exception e) {
	            System.out.println("Error copying file.");
	        }
	    }
	}