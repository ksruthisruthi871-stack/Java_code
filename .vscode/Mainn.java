import java.util.Scanner;

public class Mainn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            while (true) {
                System.out.println("\nSTUDENT MANAGEMENT SYSTEM");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter Choice: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        StudentDAO.addStudent(sc);
                        break;
                    case 2:
                        StudentDAO.displayStudents();
                        break;
                    case 3:
                        StudentDAO.updateStudent(sc);
                        break;
                    case 4:
                        StudentDAO.deleteStudent(sc);
                        break;
                    case 5:
                        System.out.println("Thank You!");
                        return;
                    default:
                        System.out.println("Invalid Choice!");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}