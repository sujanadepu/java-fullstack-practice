/*
6. Write a program to find the number of instances created for a given class.
*/
package JavaPrograms;

// Assignment 6: A static field counts all objects created for this class.
class InstanceCounter {
    static int count = 0;

    InstanceCounter() {
        count++;
    }
}

public class Q039_InstanceCount {
    public static void main(String[] args) {
        InstanceCounter first = new InstanceCounter();
        InstanceCounter second = new InstanceCounter();
        InstanceCounter third = new InstanceCounter();
        System.out.println("Number of instances created = " + InstanceCounter.count);
    }
}

