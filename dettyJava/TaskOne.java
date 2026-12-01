// Another day, another snack.
    import java.util.Scanner;

public class TaskOne{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int sum = 0;

        for (int number = 1; number <= 10; number++) {
            System.out.print("Enter score ");
            int score = input.nextInt();

            sum = sum + score;
        }

        System.out.println("Total sum: " + sum);
    }
}
     
