public class EvenIndex {

    public static void main(String[] args) {

        String word = "Programming";

        for (int count = 0; count < word.length(); count++) {

            if (count % 2 == 0) {

                System.out.print(word.charAt(count));

            }

        }

    }
}


