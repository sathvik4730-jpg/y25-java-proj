package Skillexperiments;
import java.util.Arrays;


	abstract class Statistics {
	    abstract double mean(int[] arr);
	    abstract double median(int[] arr);
	    abstract int mode(int[] arr);
	}

	class StatsImpl extends Statistics {
	    @Override
	    double mean(int[] arr) {
	        double sum = 0;
	        for(int n : arr) sum += n;
	        return sum / arr.length;
	    }

	    @Override
	    double median(int[] arr) {
	        Arrays.sort(arr);
	        int n = arr.length;
	        if(n % 2 == 0)
	            return (arr[n/2 - 1] + arr[n/2]) / 2.0;
	        else
	            return arr[n/2];
	    }

	    @Override
	    int mode(int[] arr) {
	        int maxValue = arr[0], maxCount = 0;
	        for(int i = 0; i < arr.length; ++i) {
	            int count = 0;
	            for(int j = 0; j < arr.length; ++j) {
	                if(arr[j] == arr[i]) count++;
	            }
	            if(count > maxCount) {
	                maxCount = count;
	                maxValue = arr[i];
	            }
	        }
	        return maxValue;
	    }
	}

	public class Skill8q2 {
		 
	    public static void main(String[] args) {
	        int[] data = {1, 2, 2, 3, 4, 5, 5, 5};
	        StatsImpl stats = new StatsImpl();
	        System.out.println("Mean: " + stats.mean(data));
	        System.out.println("Median: " + stats.median(data));
	        System.out.println("Mode: " + stats.mode(data));
	    }
	}