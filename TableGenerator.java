import java.util.Scanner;
public class TableGenerator{
  public static void main (String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.println("Table Generator:");
    System.out.println("Enter any Number:");
    int num= sc.nextInt();
    System.out.println("----" +num+ "TABLE---");
    for (int i=1;i<=10; i++){
      System. out.println(num + "X" +i+ "=" +(num*i));
    }
    System.out. println("Table Ready");
    sc.close();
  }
}
                       
