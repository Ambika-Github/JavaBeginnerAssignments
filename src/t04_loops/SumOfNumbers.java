package t04_loops;

// Task: Find the sum of numbers from 1 to 100 using while.
public class SumOfNumbers {
    public static void main(String[] args) {
        int i = 1;
        int sum = 0;
        while (i <= 100) {
            sum = sum + i;
            i++;
        }
        System.out.println("Sum: " + sum);
    }
}
