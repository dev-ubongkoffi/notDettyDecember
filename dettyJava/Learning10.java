//Fibonacci Basics: Use a loop to print the first 10 numbers of the Fibonacci sequence (0, 1, 1, 2, 3, 5...).






//import java.util.Scanner;

    public class Learning10{

          public static void main(String[] args){
          
          int first = 0;
            
          int second = 1;
            
          int next = 0;
              
                 System.out.println(first);
          
                 for (int count = 0; count <10; count++){
                
                      next = first + second;
                         
                      first = second;
                        
                      second = next;
                                  
                                   
                            System.out.println(next);
                     }
                
                
                }
          
          
          }
          
