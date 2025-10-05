
abstract class Person {
    protected String name;
    protected String id;

    public Person(String name, String id) {
        this.name = name;
        this.id = id;
    }
    public abstract String getRole();
    public void displayDetails() {
        System.out.println("Role: " + getRole());
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }
}
interface Login {
    boolean login(String username, String password);
}
class Student extends Person implements Login {
    private String username = "student";
    private String password = "1234";

    public Student(String name, String id) {
        super(name, id);
    }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public boolean login(String username, String password) {
        if (this.username.equals(username) && this.password.equals(password)) {
            System.out.println("Student Login Successful");
            return true;
        } else {
            System.out.println("Student Login Failed");
            return false;
        }
    }
}
class Faculty extends Person implements Login {
    private String username = "faculty";
    private String password = "abcd";

    public Faculty(String name, String id) {
        super(name, id);
    }

    @Override
    public String getRole() {
        return "Faculty";
    }

    @Override
    public boolean login(String username, String password) {
        if (this.username.equals(username) && this.password.equals(password)) {
            System.out.println("Faculty Login Successful");
            return true;
        } else {
            System.out.println("Faculty Login Failed");
            return false;
        }
    }
}
public class Lab3_CollegePortalSimulation {
    public static void main(String[] args) {
        Person student = new Student("Shreya", "S10");
        Person faculty = new Faculty("Mophare Sir", "FACULTY");
        if (((Login) student).login("student", "1234")) {
            student.displayDetails();
        }

        System.out.println("-------------------");

        if (((Login) faculty).login("faculty", "abcd")) {
            faculty.displayDetails();
        }
    }
}
