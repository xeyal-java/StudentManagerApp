package ClassWork;
import java.util.Scanner;

public class helperMethods {//This class contains the methods for the switch cases.

    public static void addMethod(StudentManager manager,Scanner sc) {
        System.out.println("Enter student name: ");
        String name = sc.nextLine();
        System.out.println("Enter student group: ");
        String group = sc.nextLine();
        System.out.println("Enter student average score: ");
        double averageScore = sc.nextDouble();
        manager.addStudent(name,group,averageScore);
        System.out.println("Student added");
    }

    public static void removeMethod(StudentManager manager,Scanner sc) {
        System.out.println("Enter student ID: ");
        Integer id = Integer.parseInt(sc.nextLine());
        manager.removeStudent(id);
        System.out.println("Student removed");
    }

    public static void updateMethod(StudentManager manager,Scanner sc) {
        System.out.println("Enter student ID: ");
        Integer id = Integer.parseInt(sc.nextLine());

        Student student = manager.getStudentById(id);
        if (student == null){
            System.out.println("Student not found!"+ id);
            return;
        }
        System.out.println("Enter student name: ");
        String name = sc.nextLine();
        System.out.println("Enter student group: ");
        String group = sc.nextLine();
        System.out.println("Enter student average score: ");
        double averageScore = sc.nextDouble();
        student.setName(name);
        student.setGroup(group);
        student.setAverageScore(averageScore);
        System.out.println("Student updated");
    }

    public static void deactivateMethod(StudentManager manager,Scanner sc) {
        System.out.println("Enter student ID: ");
        Integer id = Integer.parseInt(sc.nextLine());
        manager.deactivateStudent(id);
    }

    public static void showAllStudents(StudentManager manager,Scanner sc) {
        System.out.println("Student list");
        manager.getAllStudents();
    }

    public static void searchMethod(StudentManager manager,Scanner sc) {
        System.out.print("Enter keyword to search: ");
        String keyword = sc.nextLine();
        manager.search(keyword);

        if(keyword == null){
            System.out.println("Invalid keyword");
        }else if(keyword.isEmpty()){
            System.out.println("Invalid keyword");
        }
    }

    public static void clearMethod(StudentManager manager,Scanner sc) {
        manager.clearAll();
        System.out.println("All students cleared");
    }
    public static void exitMethod() {
        System.out.println("Program stopped.");

}
}

