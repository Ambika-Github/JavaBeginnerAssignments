package t05_arrays;

// Task: Find the largest number in an array.
public class LargestNumber {
    public static void main(String[] args) {
        int[] numbers = {12, 45, 7, 89, 23};
        int largest = numbers[0];
        for (int n : numbers) {
            if (n > largest) {
                largest = n;
            }
        }
        System.out.println("Largest: " + largest);
    }
}
