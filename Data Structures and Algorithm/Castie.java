import java.util.*;

public class Castie {
    public static void main(String[] args) {
        System.out.print("Enter value of x: ");
        Scanner sc = new Scanner(System.in);
        
        int x = sc.nextInt();  // Declare x only once

        if (x % 2 == 0) {
            System.out.println("It is an even number.");
        } else {
            System.out.println("It is an odd number.");
        }
    }
}
