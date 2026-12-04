public class DinnerDay3{

    public static void main(String[] args){
    
    
        String sentence = "";
        
        String[] words = sentence.split(" ");
        
        int count = 0;
    
        for (int counter =0; counter<words.length; counter++){
        
        
           if (words[counter].length() > 5) {
           
            count++;
} 
        
        }
    
             System.out.println(count);
     
    }
    
    
         }
