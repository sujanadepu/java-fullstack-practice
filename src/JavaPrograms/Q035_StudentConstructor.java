/*
3. Convert the above two programs using constructors.

Student program: Create a class with data members rollNum, studName,
mark1, mark2, mark3 and totalMarks. Use a constructor to initialize all
fields except totalMarks. Create calculateTotal() to calculate totalMarks
and displayStudDetails() to display rollNum, studName and totalMarks.
Create a main class to test the functionality.
*/
package JavaPrograms;

// Initialize student details using a parameterized constructor.
class StudentConstructor {
    int rollNum;
    String studName;
    int mark1, mark2, mark3;
    int totalMarks;

    StudentConstructor(int rollNum, String studName, int m1, int m2, int m3) {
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

public class Q035_StudentConstructor {
    public static void main(String[] args) {
        StudentConstructor s1 = new StudentConstructor(101, "Rakesh", 80, 75, 90);
        s1.calculateTotal();
        s1.displayStudDetails();
    }
}

