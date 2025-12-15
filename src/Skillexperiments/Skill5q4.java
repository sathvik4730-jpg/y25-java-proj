package Skillexperiments;
import java.util.*;
public class Skill5q4 {
	 public static int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
	        int originalColor = image[sr][sc];
	        if (originalColor == newColor) return image;   // No change needed

	        dfs(image, sr, sc, originalColor, newColor);
	        return image;
	    }

	    private static void dfs(int[][] image, int r, int c, int originalColor, int newColor) {
	        int rows = image.length;
	        int cols = image[0].length;

	        // Boundary + color check
	        if (r < 0 || r >= rows || c < 0 || c >= cols || image[r][c] != originalColor) {
	            return;
	        }

	        // Replace color
	        image[r][c] = newColor;

	        // Explore 4-directionally (up, down, left, right)
	        dfs(image, r - 1, c, originalColor, newColor);
	        dfs(image, r + 1, c, originalColor, newColor);
	        dfs(image, r, c - 1, originalColor, newColor);
	        dfs(image, r, c + 1, originalColor, newColor);
	    }

	    // Test the code
	    public static void main(String[] args) {
	        int[][] image = {
	            {1, 1, 1},
	            {1, 1, 0},
	            {1, 0, 1}
	        };

	        int sr = 1, sc = 1, newColor = 2;

	        int[][] result = floodFill(image, sr, sc, newColor);

	        for (int[] row : result) {
	            System.out.println(Arrays.toString(row));
	        }
	    }


}