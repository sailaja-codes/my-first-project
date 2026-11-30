import java. util.Scanner;
public class Calculator{
  public static void main (String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter First Number :");
    int num1= sc.nextInt();
    System.out.println(" Enter Second Number:");
    int num2= sc.nextInt();
    System.out.println(" Result:");
    System.out.println("Add: " + (num1+num2));
    System.out.println("Substract: " +(num1-num2));
    System.out.println("Multiplication: " + (num1*num2));
    System.out.println("Divide: " + (num1/num2));
    System.out.println("Calculation done!");
  
sc.close();
  }
}
