package t06_methods;

// Task: Write a method that returns the square of a number.
public class SquareNumber {
    static int square(int n) {
        return n * n;
    }

    public static void main(String[] args) {
        System.out.println("Square of 8: " + square(8));
    }
}
