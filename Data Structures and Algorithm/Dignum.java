public class Dignum {
    public static int sumDigits(int number) {
        int sum = 0;
        while (number > 0) {
            int digit = number % 10;
            sum += digit;
            number /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        int num = 12345;
        int result = sumDigits(num);
        System.out.println("Sum of digits of " + num + " is " + result); // Output: 15
    }
}
