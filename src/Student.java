
public class Student {

    private int id;
    private String name;
    private int age;
    private String department;
    private double marks;

    // Constructor
    public Student(int id, String name, int age,
                   String department, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.marks = marks;
    }

    // Get student ID
    public int getId() {
        return id;
    }

    // Update student details
    public void updateDetails(String name, int age,
                              String department, double marks) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.marks = marks;
    }

    // Display student details
    public void displayDetails() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);
        System.out.println("--------------------------");
    }
}
