import java.util.Scanner;

public class StudentApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Edit Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Search Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Roll Number: ");
                    int roll = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Grade: ");
                    String grade = sc.nextLine();

                    if (name.isEmpty() || grade.isEmpty()) {
                        System.out.println("Fields cannot be empty.");
                        break;
                    }

                    manager.addStudent(new Student(roll, name, grade));
                    System.out.println("Student added.");
                    break;

                case 2:
                    System.out.print("Enter Roll Number: ");
                    roll = sc.nextInt();
                    sc.nextLine();

                    Student s = manager.searchStudent(roll);
                    if (s == null) {
                        System.out.println("Student not found.");
                        break;
                    }

                    System.out.print("New Name: ");
                    s.setName(sc.nextLine());

                    System.out.print("New Grade: ");
                    s.setGrade(sc.nextLine());

                    manager.removeStudent(roll);
                    manager.addStudent(s);

                    System.out.println("Student updated.");
                    break;

                case 3:
                    System.out.print("Enter Roll Number: ");
                    roll = sc.nextInt();

                    System.out.println(
                            manager.removeStudent(roll)
                                    ? "Student removed."
                                    : "Student not found."
                    );
                    break;

                case 4:
                    System.out.print("Enter Roll Number: ");
                    roll = sc.nextInt();

                    s = manager.searchStudent(roll);
                    System.out.println(
                            s != null ? s : "Student not found."
                    );
                    break;

                case 5:
                    for (Student st : manager.getAllStudents()) {
                        System.out.println(st);
                    }
                    break;

                case 6:
                    System.out.println("Exiting Application");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
