//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int arr[] = sc.nextInt();

//     }
    
    
// }
import java.util.*;
import java.util.Scanner;

 public class TreeSetDemo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        boolean exit = false;
        int choice;

        TreeSet<String> names = new TreeSet<>();

        System.out.println("Default size of TreeSet: " + names.size());

        while (!exit) {
            System.out.println("\n=== TreeSet Operations Menu ===");
            System.out.println("1. Add a name");
            System.out.println("2. Remove a name");
            System.out.println("3. Search for a name");
            System.out.println("4. Remove all names");
            System.out.println("5. Is the set empty?");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            while (!input.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                input.next(); // skip invalid input
            }
            choice = input.nextInt();
            input.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter a name to add: ");
                    String nameToAdd = input.nextLine().trim();
                    if (!nameToAdd.isEmpty()) {
                        names.add(nameToAdd);
                        System.out.println("Name added.");
                    } else {
                        System.out.println("Name cannot be empty.");
                    }
                    break;

                case 2:
                    System.out.print("Enter a name to remove: ");
                    String nameToRemove = input.nextLine().trim();
                    if (names.remove(nameToRemove)) {
                        System.out.println("Name removed.");
                    } else {
                        System.out.println("Name not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter a name to search: ");
                    String nameToSearch = input.nextLine().trim();
                    if (names.contains(nameToSearch)) {
                        System.out.println("Name found.");
                    } else {
                        System.out.println("Name not found.");
                    }
                    break;

                case 4:
                    names.clear();
                    System.out.println("All names removed.");
                    break;

                case 5:
                    if (names.isEmpty()) {
                        System.out.println("The set is empty.");
                    } else {
                        System.out.println("The set is not empty.");
                        System.out.println("Current names: " + names);
                    }
                    break;

                case 6:
                    exit = true;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Please select between 1 and 6.");
            }
        }

        input.close();
    }


