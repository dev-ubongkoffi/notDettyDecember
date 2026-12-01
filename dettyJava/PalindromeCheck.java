public class PalindromeCheck {

    public static void main(String[] args) {

        String word = "Ubong";
        String reversed = "";

        for (int count = word.length() - 1; count >= 0; count--) {
            reversed += word.charAt(count);
        }

        if (word.equals(reversed)) {
            System.out.println("Palindrome");
            
        } else {
            System.out.println("Not a palindrome");
        }
    }
}



if (word.equals(reversed)) {
            System.out.println("Palindrome");
