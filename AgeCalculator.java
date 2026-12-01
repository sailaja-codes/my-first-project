import java.util.Scanner;
public class AgeCalculator{
  public  static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.println("Age Calculator");
    System.out.println("What is your name?");
   String name =sc.nextLine();
   System.out.println("Hi" +name+ "!which your were u born?");
    int birthYear = sc.nextInt();
    int CurrentYear=2026;
    int age= CurrentYear-birthYear;
    System.out.println("---Result---");
    System.out.println("Hello" + name);
    System.out.println("Your Age is : "+ age);
    if (age>==18){
      System.out.println("you are adult");
    }
    else{
      System.out.println("You are young");
    }
    sc.close();
  }
}
      
    
                                
