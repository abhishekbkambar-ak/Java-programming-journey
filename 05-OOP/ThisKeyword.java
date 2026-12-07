class StudentInfo {

    String name ;
    int age ;

    StudentInfo(String name , int age ){

        this.name = name ;
        this.age = age ;
    }

    void displayDetails(){
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
    }
    
}

public class ThisKeyword{
    public static void main(String[] args) {
        StudentInfo student1 = new StudentInfo("Abhishek", 21);
        StudentInfo student2 = new StudentInfo("Rahul" , 22);

        student1.displayDetails();
        student2.displayDetails();
    }
}