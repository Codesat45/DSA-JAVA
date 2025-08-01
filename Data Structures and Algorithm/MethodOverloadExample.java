public class MethodOverloadExample{

    void display() {
        System.out.println("Display method with no parameters");
    }

    void display(int a) {
        System.out.println("Display method with one int: " + a);
    }

    void display(int a, int b) {
        System.out.println("Display method with two ints: " + a + " and " + b);
    }

    void display(String s) {
        System.out.println("Display method with String: " + s);
    }

    public static void main(String[] args) {
        MethodOverloadExample obj = new MethodOverloadExample();
        obj.display();
        obj.display(10);
        obj.display(5, 15);
        obj.display("Hello!");
    }
}
