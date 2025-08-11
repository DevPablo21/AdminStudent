public class Student {
    private int ID;
    private String name;
    private int age;
    private double grades;

    public Student(int ID, String name, int age , double grades){
        this.ID = ID;
        this.name = name;
        this.age = age;
        this.grades = grades;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGrades(double grades) {
        this.grades = grades;
    }

    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGrades() {
        return grades;
    }

    public String toString(){
        return "Id: " + ID + ", Name: " + name + ", Age: " + age + ", Grade: " + grades;
    }
}
