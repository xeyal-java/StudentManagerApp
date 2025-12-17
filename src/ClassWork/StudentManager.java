package ClassWork;
import java.util.ArrayList;

public class StudentManager {

    private final ArrayList<Student> students =  new ArrayList<Student>();
    private Integer nextId = 1;


    public void addStudent(String name, String group, Double score){
        var student = new Student();
        student.setActive(true);
        student.setId(nextId++);
        student.setGroup(group);
        student.setName(name);
        student.setAverageScore(score);

        students.add(student);
    }


    public void removeStudent(Integer id){
        for (Student student : students) {
            if (student.getId().equals(id)) {
                students.remove(student);
                System.out.println("Student "+id+" has been removed");
            }
        }
    }

    public void updateStudent(Integer id,String newName,String newGroup, Double newScore){
        var student = getStudentById(id);
        if(student == null){
            System.out.println("Student "+id+" not found");
        }else {
            student.setId(id);
            student.setName(newName);
            student.setGroup(newGroup);
            student.setAverageScore(newScore);
            System.out.println("Student updated: " + student);
        }

    }

    public void deactivateStudent(Integer id){
        var student = getStudentById(id);
        if (student != null) {
            student.setActive(false);
            System.out.println("Student " + id + " deactivated");
        } else {
            System.out.println("Student not found");
        }
    }

    public void search(String keyword){
        for(Student student : students){
            if(student.getName().toLowerCase().contains(keyword.toLowerCase())){
                System.out.println(student);
            }else{
                System.out.println("Student not found");
            }
        }
    }

    public void showAll(){
        if(students.isEmpty()){
            System.out.println("Student list is empty");
            return;
        }
        for(Student student : students){
            System.out.println(student);
        }
    }

    public void clearAll(){
        students.clear();
        System.out.println("Student list deleted");
    }

    public Student getStudentById(Integer id){
        for(var student : students){
            if (student.getId().equals(id)){
                return student;
            }
        }
        return null;

    }

    public void getAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No Student available.");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
        }
    }


}
