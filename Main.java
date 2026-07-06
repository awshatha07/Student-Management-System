import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        boolean running = true;

        while (running) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {

                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Student Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                Student s1 = new Student(id, name, age, department);
                manager.addStudent(s1);

            } else if (choice == 2) {

                manager.viewStudents();

            } else if (choice == 3) {

                System.out.print("Enter Student ID to Search: ");
                int searchId = sc.nextInt();

                manager.searchStudent(searchId);

            }else if (choice == 4) {

                System.out.print("Enter Student ID to Update: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Name: ");
                String name = sc.nextLine();

                System.out.print("Enter New Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Department: ");
                String department = sc.nextLine();

                manager.updateStudent(id, name, age, department);

            }
            else if (choice == 5) {

                System.out.print("Enter Student ID to Delete: ");
                int id = sc.nextInt();

                manager.deleteStudent(id);

            }
            else if (choice == 6) {

                System.out.println("Thank You!");
                running = false;

            }
             else {

                System.out.println("Invalid Choice!");

            }
        }

        sc.close();
    }
}