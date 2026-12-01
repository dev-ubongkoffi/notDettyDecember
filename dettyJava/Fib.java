//Fibonacci Basics: Use a loop to print the first 10 numbers of the Fibonacci sequence (0, 1, 1, 2, 3, 5...).





    public class Fib{

          public static void main(String[] args){
          
             int firstnumber = 0;
             
             int secondnumber = 1;
             
             int next = 0;
             
             System.out.println(firstnumber);
             
             
                for (int count = 0; count <9; count++){
                
                
                   next = firstnumber+secondnumber;
                 
                    firstnumber = secondnumber;
                 
                   secondnumber = next;
                 
                              System.out.println(next);
                         
                         
       }
                         
                         
               }
                             
                             
                     }
