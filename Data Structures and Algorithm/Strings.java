import java.util.*;
public class Strings{
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // String name = sc.nextLine();
        // System.out.println("Your name is : "+name);
        StringBuilder sb = new StringBuilder("hello");
        for (int i = 0; i < sb.length()/2; i++) {
            int front = i;
            int back = sb.length() -1 - i;
            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);
            sb.setCharAt(front, backChar);
            sb.setCharAt(back, frontChar);
            
        }
        System.out.println(sb);
    }
}