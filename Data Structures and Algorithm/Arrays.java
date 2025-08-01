import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int numbers[] = new int[size];


        int[] marks = new int[3];
        marks[0]=90;
        marks[1]=96;
        marks[2]=99;
        for (int i = 0; i < size; i++) {
            System.out.println(numbers[i]);

        }
    }

}
