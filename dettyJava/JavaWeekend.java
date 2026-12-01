// This is my first Java Code
//public class JavaWeekend{
     //public static void main(String[] args){
       //System.out.println ("Hello World");
       //String name = "Nigeria";
       //int age = 24;
       
    //}
   //}
   
   
   
   
   //boolean isStudent=true;
   
   import java.util.Scanner;
   
   public class JavaWeekend{
     public static void main(String[] args){
     
         Scanner input = new Scanner(System.in);
         
         int sum = 0;
         
         System.out.println("enter first number");
         int number1 = input.nextInt();
         
         System.out.print("enter second number");
         int number2 =input.nextInt();
         
         sum = (number1 + number2);
         System.out.println("The sum of numbers is" + sum);
         
        }
         
     }
         
        a =10;
        b =20;
        System.out.print(a+b);
        
     
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your height: ");
        double height = input.nextDouble();

        System.out.println("Your height is " + height);
    }
}

//nextLine() - complete line of text
//next() - one word
//nextInt() - whole number
//nextDouble() - decimal number
//nextBoolean() - true/false



System.out.println("your name is:" + "" "udoh")
System.out.println("your name is:" + " " "udoh")




Math.pow()







score = int(input("Enter your examination score: "))

if score >= 70:
    print("Grade: A")
    print("Excellent performance!")

elif score >= 60:
    print("Grade: B")
    print("Good performance!")

elif score >= 50:
    print("Grade: C")
    print("You passed!")

else:
    print("Grade: F")
    print("You failed. Try again!")
    
    
    
    
    
username = input("Enter username: ")
password = input("Enter password: ")

if username == "admin":
if password == "12345":
    print("Login successful!")
    print("Welcome, Admin.")
else:
    print("Incorrect password.")
else:
    print("Username not found.")
    
    
    
    
Write a method called calculateSum() that:
1. Accepts two integer parameters: a and b.
2. Adds the two numbers.
3. Returns the result.
4. Call the method using 25 and 35.
5. Print the returned result.




public class Methoding{
  public static int CalculateSum(int a, int b){
      int sum = 0;
      sum = a + b;
      return sum
      
      
      
 public static void main(Strin[] args){     
      
  int result = CalculateSum(25, 35){
  System.out.println(result);
  
  }
  
   }
   
   
   public class Methoding {

    public static int calculateSum(int a, int b) {
        int sum = a + b;
        return sum;
    }

    public static void main(String[] args) {
        int result = calculateSum(25, 35);
        System.out.println(result);
    }
}
Exercise 4: Calculate Average (20 marks)
Write a Java program that:
1. Creates a method called calculateAverage().
2. Accepts three integer scores.
3. Calculates their average.
4. Returns the average as a double.
5. Calls the method using 70, 80 and 90.
6. Prints the result.
Expected output:



public class SwitchedDay{
    public static void main(String() args){
    
    int day = 4;
    
    switch(day){
    
      case 1:
      System.out.println("Monday");
      break;
      
      
      case 2:
      System.out.println("Tuesday");
      break;
      
      case 3:
      System.out.println("Wednesday");
      break;
      
      
      default:
      System.out.println("Invalid day");
      
      
      }
      
  }
  
  
  
  
  
  EXERCISE 6: Calculator Using Scanner and Switch (15 Marks)
Question
Create a Java calculator that:
1. Collects two numbers from the user.
2. Displays four operations:
   - Addition
   - Subtraction
   - Multiplication
   - Division
3. Allows the user to select an operation.
4. Uses a switch statement to perform the calculation.
5. Prevents division by zero.
  
  
  import java.util.Scanner;
  
  public class JavaCalculator{
       public  static void main(String[] args){
       
          Scanner input = new Scanner(System.in);
          
          Systemt.out.print("enter first number");
          int number1 = input.nextInt();
          
          System.out.print("enter second number");
          int number2 = input.nextInt();
          
          
          
        switch(){
        
        case 1:
            System.out.println("addition:" + (number1 + number2));
            break;
            
        case 2:
            System.out.println("subtraction:" + (number1 -number2));
           
       
      } 
       
       }
       
       import java.util.Scanner;

public class Methoding {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        System.out.println("Choose an operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        int choice = input.nextInt();

        switch (choice) {

            case 1:
                System.out.println("Result: " + (num1 + num2));
                break;

            case 2:
                System.out.println("Result: " + (num1 - num2));
                break;

            case 3:
                System.out.println("Result: " + (num1 * num2));
                break;

            case 4:
                if (num2 != 0) {
                    System.out.println("Result: " + (num1 / num2));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid operation");
        }

        input.close();
    }
}
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
