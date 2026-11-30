import java.util.Scanner;
import java.util.Random;
public class GuessGame1{
  public static void main(String[] arags){
    Scanner sc=new Scanner(System.in);
    Random rand= new Random();
     int secert= rand.nextInt(10) +1;
    int guess =0;
    System.out.println("Guess Number:");
    System.out.println(" I am hiding Number from 1 to 10, Guess the number!");
    while(guess!=secert){
      System.out.println("Guess Chey:");
      guess=sc.nextInt();
      if(guess<secert){
        System.out.println("tell some large number:");
      }else if(guess>secert){
        System.out.println("tell some Small Number:");
      }else{
        System.out.println("WOW! correct  Sailaja!");
      }
    }
    sc.close();
  }
}
        
