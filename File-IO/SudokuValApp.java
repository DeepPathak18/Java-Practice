import java.io.*;
import java.util.*;

public class SudokuValApp {

    public static void main(String[] args) {
        String fName = "sudoku.txt";
        int[][] brd = new int[9][9];

        // Create a dummy valid sudoku file for demonstration
        try (FileWriter writer = new FileWriter(fName)) {
            writer.write("5 3 4 6 7 8 9 1 2\n");
            writer.write("6 7 2 1 9 5 3 4 8\n");
            writer.write("1 9 8 3 4 2 5 6 7\n");
            writer.write("8 5 9 7 6 1 4 2 3\n");
            writer.write("4 2 6 8 5 3 7 9 1\n");
            writer.write("7 1 3 9 2 4 8 5 6\n");
            writer.write("9 6 1 5 3 7 2 8 4\n");
            writer.write("2 8 7 4 1 9 6 3 5\n");
            writer.write("3 4 5 2 8 6 1 7 9\n");
        } catch (IOException e) {
            System.out.println("Error creating dummy file: " + e.getMessage());
        }

        try (BufferedReader rdr = new BufferedReader(new FileReader(fName))) {
            for (int i = 0; i < 9; i++) {
                String ln = rdr.readLine();
                if (ln == null) {
                    System.out.println("Invalid file format: not enough rows.");
                    return;
                }
                String[] nums = ln.trim().split("\\s+");
                if (nums.length != 9) {
                    System.out.println("Invalid file format: each row must have 9 numbers.");
                    return;
                }
                for (int j = 0; j < 9; j++) {
                    brd[i][j] = Integer.parseInt(nums[j]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        if (isValid(brd)) {
            System.out.println("✅ The Sudoku solution is VALID.");
        } else {
            System.out.println("❌ The Sudoku solution is INVALID.");
        }
        System.out.println("\n\n24CE095_Deep Pathak");
    }

    public static boolean isValid(int[][] brd) {
        for (int i = 0; i < 9; i++) {
            if (!isUnq(brd[i])) return false;

            int[] col = new int[9];
            for (int j = 0; j < 9; j++) col[j] = brd[j][i];
            if (!isUnq(col)) return false;
        }

        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {
                int[] box = new int[9];
                int k = 0;
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        box[k++] = brd[row + i][col + j];
                    }
                }
                if (!isUnq(box)) return false;
            }
        }
        return true;
    }

    public static boolean isUnq(int[] nums) {
        boolean[] seen = new boolean[10];
        for (int n : nums) {
            if (n < 1 || n > 9 || seen[n]) return false;
            seen[n] = true;
        }
        return true;
    }
}
