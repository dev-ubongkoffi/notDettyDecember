import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String word = input.nextLine();

        int count = 0;

        for (int index = 0; index < word.length(); index++) {
        
        if (letter == 'a' || letter == 'e' || letter == 'i' || letter == 'o' || letter == 'u' || letter == A || letter == E || letter == I ||     letter == O|| letter == U) {

                count++;

            }

        }

        System.out.println("Number of vowels: " + count);

    }
}


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String word = input.nextLine();

        int count = 0;

        for (int index = 0; index < word.length(); index++) {

            char letter = word.charAt(index);

            if (letter == 'a' || letter == 'e' || letter == 'i' ||
                letter == 'o' || letter == 'u' ||
                letter == 'A' || letter == 'E' || letter == 'I' ||
                letter == 'O' || letter == 'U') {

                count++;
            }
        }

        System.out.println("Number of vowels: " + count);

    }
}
