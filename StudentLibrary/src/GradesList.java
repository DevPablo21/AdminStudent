import java.util.ArrayList;

public class GradesList {
    private ArrayList<Student> studentgrade;

    public GradesList() {
        studentgrade = new ArrayList<>();
    }

    public void addStudent(Student student) {
        studentgrade.add(student);
        System.out.println("Added new student: " + student.getName());
    }

    public void removeStudent(String studentName) {
        boolean removed = studentgrade.removeIf(s -> s.getName().equalsIgnoreCase(studentName));

        if (removed) {
            System.out.println("Removed Student: " + studentName);
        } else {
            System.out.println("Name not found!!");
        }
    }

    public Student searchStudent(String name) {
        for (Student s : studentgrade){
            if (s.getName().equalsIgnoreCase(name)){
                System.out.println("Student name's details found: "  + s.getName() + ", " + s.getID() + ", " + s.getAge() + ", " + s.getGrades());
                return s;
            }
        }
        return null;
    }

    public boolean editStudent(String Sname, int Sage, double Sgrade){
        Student student = searchStudent(Sname);
        System.out.println("Student found:");
        if (student != null){
            student.setName(Sname);
            student.setAge(Sage);
            student.setGrades(Sgrade);
            return true;
        }
        return false;
    }



    public double calculateAvgGrade() {
        double total = 0;
        for (Student s : studentgrade) {
            total += s.getGrades() / 100;


        }
        return total;
    }

    public void display() {
        studentgrade.forEach(System.out::println);

        System.out.println("Total average of the class: " + calculateAvgGrade());
    }

}
