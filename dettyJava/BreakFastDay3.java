//input = "I love Programming"

// output = ["I" "Love" "Programming"]



public class BreakFastDay3 {

    public static String[] ArrayWords(String sentence) {

        String[] words = sentence.split(" ");

        return words;
        
        
        

    }

    public static void main(String[] args) {

        String[] result = ArrayWords("I love Programming");

        for (int count = 0; count < result.length; count++) {
            System.out.println(result[count]);
        }

    }
}
