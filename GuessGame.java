import java.util.Scanner;
import java.util.Random;
public class GuessGame{
  public static void main(String[] arags){
    Scanner sc= new Scanner(System.in);
    Random rand= new Random();
    int secret = rand.nextInt(10)+1;
    System.out.println("Guess Game:");
    System.out.println(" I hide the numbers from 1 t0 10 , guess number!");
    int guess= sc.nextInt();
    if(guess==secret){
      System.out.println("WOW! Correct Number");
    }else{
      System.out.println("oops! wrong number");
      System.out.println("Try Again");
    }
    sc.close();
  }
}
      
