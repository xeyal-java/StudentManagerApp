package ClassWork;
import java.util.ArrayList;
import java.util.Scanner;

import static ClassWork.helperMethods.*;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        var students = new ArrayList<Student>();
        var StudentManager = new StudentManager();
        var helperMethhods= new helperMethods();


        boolean running = true;
        while (running) {
            System.out.println("====== TASK MANAGER ======");
            System.out.println("1. Add student");
            System.out.println("2. Remove student");
            System.out.println("3. Update student");
            System.out.println("4. Deactivate student");
            System.out.println("5. Show all students");
            System.out.println("6. Search students");
            System.out.println("7. Clear all");
            System.out.println("8. Exit");

            Integer chocie = sc.nextInt();
            sc.nextLine();

            switch (chocie) {
                case 1 -> addMethod(StudentManager,sc);
                case 2 -> removeMethod(StudentManager,sc);
                case 3 -> updateMethod(StudentManager,sc);
                case 4 -> deactivateMethod(StudentManager,sc);
                case 5 -> showAllStudents(StudentManager,sc);
                case 6 -> searchMethod(StudentManager,sc);
                case 7 -> clearMethod(StudentManager,sc);
                case 8 -> exitMethod();
                default -> System.out.println("Invalid choice, try again.");
            }

        }
    }

}
