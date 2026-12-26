package JavaPrograms;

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

class Books{
    int bno;
    String bname;
    double price;
    Books(int bno, String bname, double price){
        this.bno=bno;
        this.bname=bname;
        this.price=price;
    }
    void display(){
        System.out.println("Book Number ="+bno+" "+"book name ="+bname+" "+"Price ="+price);
    }
}

class SpecialEditionBooks extends Books{
    double discount;
    SpecialEditionBooks(int bno, String bname, double price, double discount){
        super(bno, bname, price);
        this.discount=discount;
    }
    @Override
    void display(){
        super.display();
        System.out.println("Discount ="+discount);
    }
}

public class PracticeHere{
    public static void main(String[] args){
        Books b1=new Books(100, "java basics", 500);
        b1.display();
        SpecialEditionBooks b2=new SpecialEditionBooks(200, "java advance", 800, 200);
        b2.display();
    }
}