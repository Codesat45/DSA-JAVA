public class Largest {
    public static void main(String[] args) {

        int arr[] = {10, 5, 25, 7, 90, 12}; // initialize array

        int largest = arr[0]; // assume first element is largest

        for(int i = 1; i < arr.length; i++){ // start from index 1
            if(arr[i] > largest){  // compare element not length
                largest = arr[i];
            }
        }

        System.out.println("Largest element is : " + largest);
    }
}
