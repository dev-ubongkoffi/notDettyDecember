public class NumberIndex {

    public static void main(String[] args) {

        int[] numbers = {5,10, 25, 40, 55, 60};

        int target = 40;

        int index = -1;

        for (int count = 0; count < numbers.length; count++) {

            if (numbers[count] == target) {

                index = count;

                break;

            }

        }

        System.out.println("The number is at index: " + index);

    }
}
