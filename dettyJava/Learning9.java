// Vowel Counter: Write a loop that counts how many vowels (a, e, i, o, u) are in a given sentence.

import java.util.Scanner;

    public class Learning9{

          public static void main(String[] args){
        
          
             Scanner input = new Scanner(System.in);
             
               System.out.print("enter a word");
             
                  String word = input.nextLine();
                  
                  
                  int VowelCount = 0;
                  
            
             
        for (int count = 0; count<word.length(); count++){
        
               char letter = word.charAt(count);
         
   if (letter == 'a' || letter == 'A' || letter == 'e' || letter == 'E' || letter == 'I' || letter == 'i' || letter == 'o' || letter == 'O' || letter  =='u' || letter == 'U'){
              
                 VowelCount++;
                 
                 }
                   
                   
                   
                       }
             
             
                                 System.out.println(VowelCount);
             
             
             }
             
             
                 }
                 
                 
   
