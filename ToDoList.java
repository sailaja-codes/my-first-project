import java.util.Scanner;

public class ToDoList{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
      System.out.println("==MY TO-DO LIST- Sailaja==");
    System.out.println("What is Today's First Plan");
    String s1 = sc.nextLine();
    System.out.println("What is Second Plan");
    String s2 = sc.nextLine();
    System.out.println("What is Third Plan");
    String s3 = sc.nextLine();

    System.out.println("---Today's Plan---");
    System.out.println("First.[]" +s1);
    System.out.println("Second.[]" +s2);
    System.out.println("Third.[]" +s3);
    System.out.println("All the best sailaja! for your Dubai  job Dream");

    sc.close();
  }
}
      
      
