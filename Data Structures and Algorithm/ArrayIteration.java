public class ArrayIteration {
    public static void main(String[] args) {
        int[] arr={10,20,30};
        System.out.println("For loop:");
        for (int i = 0; i < args.length; i++) {
            System.out.println(arr[i]+ " ");
            
        }
        System.out.println("\nFor eachloop: ");
        for(int val:arr){
            System.out.println(val+ " ");
        }
    }
    
}
