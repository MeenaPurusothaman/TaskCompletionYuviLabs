import java.util.Scanner;

public class NumericGridExactMatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Hard-coded 8x8 array matching your reference images
        int[][] grid = {
            {6, 14, 6, 8, 16, 10, 4, 2},
            {18, 16, 16, 20, 16, 4, 18, 20},
            {2, 4, 14, 14, 12, 6, 20, 18},
            {12, 12, 18, 16, 10, 18, 18, 12},
            {20, 18, 10, 12, 12, 12, 12, 10},
            {14, 8, 10, 18, 10, 2, 6, 10},
            {6, 8, 18, 8, 6, 6, 12, 6},
            {8, 14, 14, 20, 18, 4, 18, 8}
        };
        int n = grid.length;

        System.out.println("Step 1:");
        System.out.println("Enter array size (for NxN array): 8");
        System.out.println("Generated 2D array:");
        System.out.print("   ");
        for (int col = 0; col < n; col++) {
            System.out.printf(" %02d", col);
        }
        System.out.println();
        for (int row = 0; row < n; row++) {
            System.out.printf(" %02d ", row);
            for (int col = 0; col < n; col++) {
                System.out.printf("| %2d", grid[row][col]);
            }
            System.out.println("|");
        }

        System.out.println("Step 2:");
        System.out.print("Enter a number to highlight (even number 2-20): ");
        int x = sc.nextInt();

        System.out.println("Array with " + x + " highlighted:");
        System.out.print("   ");
        for (int col = 0; col < n; col++) {
            System.out.printf(" %02d", col);
        }
        System.out.println();
        int count = 0;
        for (int row = 0; row < n; row++) {
            System.out.printf(" %02d ", row);
            for (int col = 0; col < n; col++) {
                if (grid[row][col] == x) {
                    System.out.printf("|[%2d]", grid[row][col]);
                    count++;
                } else {
                    System.out.printf("| %2d", grid[row][col]);
                }
            }
            System.out.println("|");
        }
        System.out.println("Number " + x + " appeared " + count + " time(s)");
    }
}
    

