class Employee{

    String name ; 
    int age ;
    double salary ;

    // Constructor
    Employee (String employeeName , int employeeAge , double employeeSalary){

        name = employeeName ;
        age = employeeAge ;
        salary = employeeSalary ;
    }
    void displayDetails(){
        
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Salary : " + salary);
        System.out.println("---------------");
    }
}

public class ConstructorExample {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Abhishek" , 25 , 30000);
        Employee emp2 = new Employee("Rahul" , 28 , 50000);
        Employee emp3 = new Employee("Anusuya" , 35 , 85000);
        Employee emp4 = new Employee("Santosh" , 26 , 40000);

        emp1.displayDetails();
        emp2.displayDetails();
        emp3.displayDetails();
        emp4.displayDetails();
        
    }
}
