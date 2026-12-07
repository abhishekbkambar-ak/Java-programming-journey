class Book{

    String title ;

    // NO - argument constructor
    Book() {
        this("Java Programming");
    }

    // Parameterized constructor
    Book(String title ){
        this.title = title ;
    }

    void display(){
        System.out.println("Book :" + title);
    }
}

public class ThisConstructorCall {
    public static void main(String[] args) {
        
        Book book1 = new Book();
        Book book2 = new Book("Java Basics");

        book1.display();
        book2.display();
    }    
}
