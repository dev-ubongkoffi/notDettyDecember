public class NumberExistArray {

    public static void main(String[] args) {

        int[] numbers = {15, 30, 45, 40, 70};

        int search = 40;

        for (int count = 0; count < numbers.length; count++) {

            if (numbers[count] == search) {
                System.out.println("Number found!");
                break;
            }
        }
    }
}
