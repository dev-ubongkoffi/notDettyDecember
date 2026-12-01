// Another day, another snack.
import java.util.Scanner;

public class TaskThree {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int sum = 0;
        double average;

        for (int number = 1; number <= 10; number++) {
            System.out.print("Enter score ");
            int score = input.nextInt();

            sum = sum + score;
        }

        average = (double) sum / 10;

        System.out.println("Total sum: " + sum);
        System.out.println("Average: " + average);
    }
}
