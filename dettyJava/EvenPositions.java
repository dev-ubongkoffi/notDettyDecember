public class EvenPositions {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50, 60};

        for (int count = 0; count < numbers.length; count++) {

            if (count % 2 != 0) {

                System.out.println(numbers[count]);

            }
        }
    }
}
