public class TotalArray {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        int total = 0;

        for (int count = 0; count < numbers.length; count++) {

            total = total + numbers[count];

            System.out.println(total);

        }
    }
}





