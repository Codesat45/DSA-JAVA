public class Hollow {
    public static void main(String args[]) {
        int n = 4; // number of rows
        int m = 5; // number of columns
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                // Print '*' for the border and space for the hollow part
                if (i == 1 || j == 1 || i == n || j == m) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            // Move to the next line after each row
            System.out.println();
        }
    }
}
