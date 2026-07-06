
import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    void addStudent(Student student) {
        students.add(student);
        System.out.println("Student Added Successfully!");
    }

    void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    void searchStudent(int id) {

        boolean found = false;

        for (Student s : students) {

            if (s.id == id) {
                System.out.println("\nStudent Found!");
                s.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }
    }

    void updateStudent(int id, String name, int age, String department) {

        boolean found = false;

        for (Student s : students) {

            if (s.id == id) {

                s.name = name;
                s.age = age;
                s.department = department;

                System.out.println("Student Updated Successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }
    }

    void deleteStudent(int id) {

        boolean found = false;

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).id == id) {
                students.remove(i);
                System.out.println("Student Deleted Successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }
    }
}