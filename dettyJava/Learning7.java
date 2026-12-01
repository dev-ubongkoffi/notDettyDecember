//Multiplication Table: Ask the user for a number (e.g., 5). Use a loop to print its multiplication
//table from 1 to 10 (e.g., "5 x 1 = 5").



import java.util.Scanner;

public class Learning7{

          public static void main(String[] args){
        
          
             Scanner input = new Scanner(System.in);
             
                    System.out.print("enter a number: ");
                    
                        int number = input.nextInt();
                        
                                  int product = 0;
          
        
    for (int count =1; count <=10; count++){
    
     
          
          product = number *count;
          
               System.out.println( number + " * " +  count + "=" + product);
    
        
          }
          
               
                }
                
                    }
                    
                  




































