
class Students {

    String name;
    int age;

    // Default (No-argument) Constructor
    Students() {
        name = "Abhishek";
        age = 21;
    }

    // Parameterized Constructor
    Students(String studentName, int studentAge) {
        name = studentName;
        age = studentAge;
    }

    void displayDetails() {
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
    }
}

public class Main {

    public static void main(String[] args) {

        // No-argument Constructor
        Students student1 = new Students();

        // Parameterized Constructor
        Students student2 = new Students("Rahul", 22);

        student1.displayDetails();
        student2.displayDetails();
    }
}
