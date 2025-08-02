import java.util.ArrayList;
import java.util.Scanner;

public class StudentNameManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> studentNames = new ArrayList<>();

        
        System.out.print("Enter the number of students to add initially: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter name of student " + i + ": ");
            String name = sc.nextLine();
            studentNames.add(name);
        }

        
        int choice;
        do {
            System.out.println("\n=== Student Name Manager ===");
            System.out.println("1. Add a Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Remove a Student");
            System.out.println("4. Search a Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter name to add: ");
                    String nameToAdd = sc.nextLine();
                    studentNames.add(nameToAdd);
                    System.out.println(nameToAdd + " has been added.");
                    break;

                case 2:
                    if (studentNames.isEmpty()) {
                        System.out.println("Student list is empty.");
                    } else {
                        System.out.println("Student List:");
                        for (String student : studentNames) {
                            System.out.println("- " + student);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter name to remove: ");
                    String nameToRemove = sc.nextLine();
                    if (studentNames.remove(nameToRemove)) {
                        System.out.println(nameToRemove + " has been removed.");
                    } else {
                        System.out.println(nameToRemove + " not found in the list.");
                    }
                    break;

                case 4:
                    System.out.print("Enter name to search: ");
                    String nameToSearch = sc.nextLine();
                    if (studentNames.contains(nameToSearch)) {
                        System.out.println(nameToSearch + " is present in the list.");
                    } else {
                        System.out.println(nameToSearch + " not found.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select from 1 to 5.");
            }

        } while (choice != 5);

        sc.close();
    }
}
