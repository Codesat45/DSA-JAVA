import java.util.Scanner;

public class whil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int counter= sc.nextInt();
        int i = 0;
        while(i<counter){
            if(i==5){
                i++;
                break;
            }
        System.out.println(i);
        ++i;
        }
    }
    
}
