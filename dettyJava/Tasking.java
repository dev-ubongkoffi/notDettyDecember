public class Tasking {
    public static void main(String[] args) {

        int age = 28;

        System.out.println(age > 18);
        System.out.println(age < 18);
        System.out.println(age == 28);
        System.out.println(age != 28);
    }
}

Challenge 1: Student Score Calculator
Write a Java program that:
1. Uses Scanner to collect scores for three subjects.
2. Calculates the total score.
3. Calculates the average score.
4. Displays whether the student's average is greater than or equal to 50.
5. Displays the remainder when the total score is divided by 3.


import java.util.Scanner;
public class AverageCalcultor{

  public static void main(String[] args){
    Scanner input =  new Scanner(System.in);
    
    int totalscore=0;
    double averagescore = 0;
    
    System.out.print("enter score for subject1");
    int subject1 = input.nextInt();
    
    System.out.print("enter score for subject2");
    int subject2 = input.nextInt();
  
   System.out.print("enter score for subject3");
    int subject3 = input.nextInt();
  
  totalscore = ( subject1 + subject2 + subject3);
  averagescore = (totalscore/3.0);
  
  System.out.println("average >=50:" + averagescore >=50);
  System.out.println("remainder is:" + totalscore % 3);
  
  }
 }
 
 
 
 public class Main {

    public static void main(String[] args) {

        int score = 75;

        if (score >= 70) {
            System.out.println("Grade A");

        } else if (score >= 60) {
            System.out.println("Grade B");

        } else if (score >= 50) {
            System.out.println("Grade C");

        } else if (score >= 45) {
            System.out.println("Grade D");

        } else {
            System.out.println("Grade F");
        }

    }
}




