//Take a word (e.g., "hello") and use a loop to build and print the reversed string ("olleh") without using built-in reverse functions.

  public class Learning11 {

    public static void main(String[] args) {

        String word = "hello";

        String reverse = "";

        for (int count = word.length() - 1; count >= 0; count--) {

            reverse = reverse + word.charAt(count);

        }

        System.out.println(reverse);
    }
}
