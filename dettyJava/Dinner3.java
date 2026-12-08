 public class Dinner3{
     
         public static void main(String[] args){
         
         
         int firstNumber = 0;
         
         int secondNumber= 1;
         
         int thirdNumber;
         
         System.out.print(firstNumber + " " + secondNumber + " ");
         
             for(int count = 0; count<=100; count++){
             
             
         thirdNumber = firstNumber + secondNumber;
              
        
              if (thirdNumber>100){
                  break;
              }
              
            System.out.print(thirdNumber + " ");
              
            firstNumber = secondNumber;
              
            secondNumber = thirdNumber;     
             
             
       }
         
         }
         
           }
