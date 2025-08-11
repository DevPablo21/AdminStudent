import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GradesList SD = new GradesList();
        /*
        SD.addStudent(new Student(1,"Jerome", 20, 80));
        SD.addStudent(new Student(2, "Jerry", 18, 85.5));

        SD.display();

         */
        // declared variables used for user input
        int ID;
        String name;
        int age;
        double grade;

        System.out.println("Welcome to the Student Management");
        while (true){
            // menu option
            System.out.println("1: Add a Student");
            System.out.println("2: Remove Student");
            System.out.println("3: Search Student");
            System.out.println("4: Display List");
            System.out.println("5: Edit details");
            System.out.println("6: Close/exiting the management system");

            int optionChooser;
            // choosing options from the menu using int option chooser in the switch statement
            System.out.println("Select the option:");
            optionChooser = sc.nextInt();


            switch (optionChooser){
                // add student function
                case 1:
                    try {
                        System.out.println("Enter students Id:");
                        ID = sc.nextInt();

                        System.out.println("Enter students name:");
                        name = sc.next();

                        System.out.println("Enter students age:");
                        age = sc.nextInt();

                        System.out.println("Enter students grade:");
                        grade = sc.nextDouble();

                        // collecting user inputs and storing in an arraylist
                        SD.addStudent(new Student(ID, name, age, grade));
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    break;
                // remove student function
                case 2:
                    try{
                    System.out.println("Enter the Students name that you want to remove");
                    name = sc.next();
                    SD.removeStudent(name);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    break;
                // search student function
                case 3:
                    try{
                    System.out.println("Enter the Students name that you want to search");
                    name = sc.next();
                    SD.searchStudent(name);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    break;
                // displaying a student list function
                case 4:
                   SD.display();
                    break;
                // editing a student function
                case 5:
                    try {
                        System.out.println("Please edit his/her details(name, age , grade) to update the list");
                        name = sc.next();
                        age = sc.nextInt();
                        grade = sc.nextDouble();
                        SD.editStudent(name, age, grade);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    break;

                case 6:
                    System.exit(0);



            }



        }


        //SD.searchStudent("jerome");
    }
}
