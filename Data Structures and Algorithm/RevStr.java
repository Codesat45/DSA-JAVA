import java.util.*;
// import java.util.regex.*;
public class RevStr {



// public static void main(String[] args) {

// String password = "Abc@1234";

// boolean valid = password.matches("^(?=.*[A-Z])(?=.*[a-z]) (?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$");

// System.out.println(valid);
// }
// // }
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter your password you Want to check: ");
//         String password=sc.nextLine();
//         boolean valid = password.matches(
//             "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$"
//         );
//         System.out.println(valid);
//     }
// }



// public static void main(String[] args) {

// String input = "Order123 Date2025 Total45";

// Matcher m = Pattern.compile("\\d+").matcher(input);

// while (m.find()) {

// System.out.println(m.group());
// ublic static void main(String[] args) {

// String pan = "ABCDE1234F";

// System.out.println(pan.matches("[A-Z]{5}[0-9]{4}[A-Z]"));
// // public class ParseExample {
//     public static void main(String[] args) {
//         String numberString = "123";
//         int number = Integer.parseInt(numberString);
    
//         System.out.println("Parsed integer: " + number);
// public class DoubleMethods{

// public static void main(String[] args) {

// Double obj=Double.valueOf("12.34");

// System.out.println(Double.parseDouble("56.78"));

// System.out.println(Double.toString(9.87));

// System.out.println(Double.compare (1.1, 2.2));

// System.out.println(obj.doubleValue());

// System.out.println(obj.isNaN());

// System.out.println (Double.MAX_VALUE);

// System.out.println(Double.MIN_VALUE);
// }
// }
  

// public class HashSetDemo {

//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         boolean exit = false;
//         int choice;

//         HashSet<String> names = new HashSet<>();

//         System.out.println("Default size of HashSet: " + names.size());

//         while (!exit) {
//             System.out.println("\nChoose an operation:");
//             System.out.println("1. Add a name");
//             System.out.println("2. Remove a name");
//             System.out.println("3. Search for a name");
//             System.out.println("4. Remove all names");
//             System.out.println("5. Is the set empty?");
//             System.out.println("6. Exit");
//             System.out.print("Enter your choice: ");

//             choice = input.nextInt();
//             input.nextLine(); // consume newline

//             switch (choice) {
//                 case 1:
//                     System.out.print("Enter a name to add: ");
//                     String nameToAdd = input.nextLine();
//                     names.add(nameToAdd);
//                     System.out.println("Current names: " + names);
//                     break;

//                 case 2:
//                     System.out.print("Enter a name to remove: ");
//                     String nameToRemove = input.nextLine();
//                     if (names.remove(nameToRemove)) {
//                         System.out.println("Removed successfully.");
//                     } else {
//                         System.out.println("Name not found.");
//                     }
//                     break;

//                 case 3:
//                     System.out.print("Enter a name to search: ");
//                     String nameToSearch = input.nextLine();
//                     if (names.contains(nameToSearch)) {
//                         System.out.println("Name found.");
//                     } else {
//                         System.out.println("Name not found.");
//                     }
//                     break;

//                 case 4:
//                     names.clear();
//                     System.out.println("All names removed.");
//                     break;

//                 case 5:
//                     if (names.isEmpty()) {
//                         System.out.println("The set is empty.");
//                     } else {
//                         System.out.println("The set is not empty.");
//                     }
//                     break;

//                 case 6:
//                     exit = true;
//                     System.out.println("Exiting program.");
//                     break;

//                 default:
//                     System.out.println("Invalid choice. Try again.");
//             }
//         }

//         input.close();
//     }
// }


// public class HashMapExample {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Cherry");
        map.put(4, "Date");
        map.put(5, "Elderberry");
        map.put(6, "Fig");
        map.put(7, "Grapes");
        map.put(8, "Honeydew");
        map.put(9, "Indian Fig");
        map.put(10, "Jackfruit");

        System.out.println("Get value with key 5: " + map.get(5));

        System.out.println("Contains key 7? " + map.containsKey(7));
        System.out.println("Contains value 'Date'? " + map.containsValue("Date"));

       
        map.remove(3);

        System.out.println("Size of HashMap: " + map.size());

        System.out.println("Is HashMap empty? " + map.isEmpty());

        System.out.println("\nPrinting using entrySet:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}








