// A function that returns the largest number in an Array

public class LargestArray {

    public static void main(String[] args) {

        int[] numbers = {12, 45, 7, 89, 23, 56};

        int largest = numbers[0];

        for (int count = 1; count < numbers.length; count++) {

            if (numbers[count] > largest) {

                largest = numbers[count];

            }
        }

        System.out.println("Largest number: " + largest);
    }
}
