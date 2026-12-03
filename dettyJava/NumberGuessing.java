import java.util.Scanner;

public class NumberGuessing{
    
      public static void main(String[] args){
      
      Scanner input = new Scanner(System.in);
      
      int secretNumber = 20;
      
      int guess;
      
      

for (int count = 1; count<=1000; count ++){

      System.out.print("guess the secret number: ");
      guess = input.nextInt();
      
      
      if (guess == secretNumber){
      System.out.println("Congratulations! your guess is correct.");
      break;
          }
   
    
             else if (guess >=10 && guess<20){
          
             System.out.print("your guess is close! but too low");
          
      }
          
          
      else if (guess > 20 && guess <=40){
      
      
             System.out.print("your guess is close! but too high");
             
             }
             
        
        else{
        
             System.out.print("you are far away from the answer, try again");
         
    }
            
           }
               
               
                  }
                  
                  
                  
        }
