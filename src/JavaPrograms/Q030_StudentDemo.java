/*1. Write a program which creates a class “Student” with the following
Data Members
rollNum, studName, mark1, mark2, mark3, totalMarks
Methods
setStudDetails() – which sets the values to all the data members except totalMarks.
calculateTotal() - which calculate the totalMarks
displayStudDetails() – which displays rollNum, studName and totalMarks
Create a class StudentDemo to test the functionality of Student class*/

package JavaPrograms;

class Student {

    int rollNum;
    String studName;
    int mark1, mark2, mark3;
    int totalMarks;

    void setStudDetails(int rollNum, String studName, int m1, int m2, int m3) {
        this.rollNum = rollNum;
        this.studName = studName;
        this.mark1 = m1;
        this.mark2 = m2;
        this.mark3 = m3;
    }

    void calculateTotal() {
        totalMarks = mark1 + mark2 + mark3;
    }

    void displayStudDetails() {
        System.out.println("Roll No = " + rollNum);
        System.out.println("Name = " + studName);
        System.out.println("Total Marks = " + totalMarks);
    }
}

public class Q030_StudentDemo {
    public static void main(String[] args) {

        Student s1 = new Student();

        s1.setStudDetails(101, "Rakesh", 80, 75, 90);
        s1.calculateTotal();
        s1.displayStudDetails();
    }
}