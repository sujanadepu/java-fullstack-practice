/*
7. Create a class Book with the data members bno, bname and price.
Create a class SpecialEditionBook which is a subclass of Book and has
a data member discount. Create a class BookTest with main() to test
the  above classes.
Note:
- Use constructors to give values to the data members.
- Create a method display() in Book which displays bno, bname and price.
- Override display() in SpecialEditionBook to display bno, bname and price
  using super.display(), and display the value of discount.
*/
package JavaPrograms;

class Book {
    int bno;
    String bname;
    double price;

    Book(int bno, String bname, double price) {
        this.bno = bno;
        this.bname = bname;
        this.price = price;
    }

    void display() {
        System.out.println("Book Number = " + bno);
        System.out.println("Book Name = " + bname);
        System.out.println("Price = " + price);
    }
}

class SpecialEditionBook extends Book {
    double discount;

    SpecialEditionBook(int bno, String bname, double price, double discount) {
        super(bno, bname, price); // Initialize the inherited fields.
        this.discount = discount;
    }

    @Override
    void display() {
        super.display(); // Display the Book details first.
        System.out.println("Discount = " + discount);
    }
}

public class Q043_BookTest {
    public static void main(String[] args) {
        Book book = new Book(101, "Java Basics", 500.0);
        book.display();

        System.out.println();

        SpecialEditionBook specialBook =
                new SpecialEditionBook(102, "Advanced Java", 800.0, 100.0);
        specialBook.display();
    }
}
