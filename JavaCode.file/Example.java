import java.util.Scanner;
//Ask the user to provide a string ,integer and float input and print it.
public class Example{
   public static void main(String args[])
   {
      int a;
      float b;
      String s;
      Scanner obj = new Scanner(System.in); // create a object 
 
      System.out.println("Enter a string:");
      s = obj.nextLine(); // Take string input and assign to variable 
      System.out.println("You entered string "+s);
 
      System.out.println("Enter an integer:");
      a = obj.nextInt(); 
      System.out.println("You entered integer "+a); 
 
      System.out.println("Enter a float:");
      b = obj.nextFloat(); 
      System.out.println("You entered float "+b); 
   }
}