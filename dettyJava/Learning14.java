//User Input Validation: Write a `while` loop that keeps asking the user to "Enter a positive number" until they actually enter a positive number.




import java.util.Scanner;

    public class Learning14{

          public static void main(String[] args){
          
          Scanner input = new Scanner(System.in);
          
          System.out.print("enter a positive number");
          int number = input.nextInt();
          
          
          while (number<=0){
          System.out.print("enter a positive number");
          number = input.nextInt();
          
          
    }
                System.out.println(number);
          
          }
          
          
                }  
            
