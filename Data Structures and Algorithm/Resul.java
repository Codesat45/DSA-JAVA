import java.util.Scanner;

public class Resul {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the perceentage");
        int m = sc.nextInt();
        if(m>90){
            System.out.println(" Grade A");

        }else if(m>=75){
            System.out.println("Grade B");

        }else if(m>65){
            System.out.println(" Grade C");
        }else if(m>55){
            System.out.println("Grade D");
        }else{
            System.out.println("Fail");
        }


    }
    
}
