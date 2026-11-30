class Emplooyees{

    String name ;
    int age ;
    double salary ;

    void displayDetails(){
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Salary : " + salary);
        System.out.println("----------------");
    }
}

public class MultipleObjects {
    public static void main(String[] args) {
        
        Emplooyees emp1 = new Emplooyees();

        emp1.name = "Abhishek" ;
        emp1.age = 25 ;
        emp1.salary = 30000 ;
        
        Emplooyees emp2 = new Emplooyees();

        emp2.name = "Rahul";
        emp2.age = 28 ;
        emp2.salary = 50000 ;

        Emplooyees emp3 = new Emplooyees();

        emp3.name = "Anusuya" ;
        emp3.age = 35 ;
        emp3.salary = 85000 ;

        emp1.displayDetails();
        emp2.displayDetails();
        emp3.displayDetails();

    }
}
