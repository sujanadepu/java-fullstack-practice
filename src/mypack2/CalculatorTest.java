package mypack2;

import mypack1.Calculator;

public class CalculatorTest {
    public static void main(String[] args) {
        Calculator test = new Calculator();
        System.out.println("Sum = "+test.add(23,24));
        System.out.println("multiply = "+test.multiply(25,39));
    }
}
