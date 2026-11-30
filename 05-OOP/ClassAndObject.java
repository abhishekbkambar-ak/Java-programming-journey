class Student{

    String name = "Abhishek";
    int age = 25 ;

    void displayDetails(){
        System.out.println("Name :" + name);
        System.out.println("Age :" + age);
    }
}

public class ClassAndObject{

    public static void main(String[] args) {
        
        Student student1 = new Student();

        student1.displayDetails();
    }
}