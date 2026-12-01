public class PalindromeCheck {

    public static void main(String[] args) {
    
       String word = "Ubong";
       
       String reversed = "";
       
       for(int count=word.length() -1; count>=0; count++){
       reversed += word.charAt();
       
       if(word.equals(reversed)){
       System.out.print("this is not a palindrome");
       
       }else{
       
        System.out.print("this is a palindrome");
        }
        
           }  
           
              }  
              
              
              
              
              
              
              
              
              
              
              
       
reversed number=0;

    int digit = number % 10;   

reversed number = reversed number *10 + digit;

number = number / 10



import java.util.Scanner;

public class PalindromeChecker {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int originalNumber = number;
        int reversedNumber = 0;

        while (number > 0) {

            int digit = number % 10;

            reversedNumber = reversedNumber * 10 + digit;

            number = number / 10;
        }

        if (originalNumber == reversedNumber) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not a Palindrome Number");
        }

    }
}
