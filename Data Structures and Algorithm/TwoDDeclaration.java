import java.util.*;

public class TwoDDeclaration {
    public static void main(String[] args) {
        int[][] matrix = new int[2][3]; // A 2x3 matrix initialized with zeros
        int[][] mat = { {1, 2, 3}, {4, 5, 6} }; // A 2x3 matrix with values

        // Print both matrices
        System.out.println(Arrays.deepToString(int[2][3])); // [[0, 0, 0], [0, 0, 0]]
        System.out.println(Arrays.deepToString(int []));    // [[1, 2, 3], [4, 5, 6]]
    }
}
