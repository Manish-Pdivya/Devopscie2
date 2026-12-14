
package com.example.maven_github_demo;

public class GradeCalculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
    public void checkCodeQuality() {

        int number = 10;

        if (number == 10) {
            System.out.println("Number is 10");
        }

        if (number == 10) {
            System.out.println("Number is 10 again");
        }

        String message = "Hello";
        message = "Hello";

        System.out.println(message);
    }
    public static void sonarQubeDemo() {

        String message = null;

        int length = message.length();

        System.out.println("Length: " + length);
    }
    public static void sonarQubeDemo() {

        String text = null;

        System.out.println(text.length());

    }
}
