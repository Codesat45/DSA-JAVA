import java.util.*;

public class Integ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int x = sc.nextInt();  // Only declare x once

        if (x < 0) {
            x = -x;  // Convert negative to positive
        }

        System.out.println("Modulus (positive value) is: " + x);
    }
}
