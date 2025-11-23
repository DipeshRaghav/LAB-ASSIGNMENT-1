import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();
        while (true) {
            System.out.println("===== Student Record Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int c = sc.nextInt();
            sc.nextLine();
            if (c == 1) {
                Student s = new Student();
                s.inputDetails(sc);
                list.add(s);
            } else if (c == 2) {
                for (Student s: list) {
                    s.displayDetails();
                    System.out.println("-----------------"); 
                }
            } else if (c == 3) {
                System.out.println("Exiting the application. Goodbye!");
                break;
            } else System.out.println("Invalid choice.");
        }
        sc.close();
    }
}
