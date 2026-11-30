import java.util.Scanner;
public class TableGenerator{
  public static void main (String[] args){
    System.out.println("Table Generator:");
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter any Number:");
    int num= sc.nextINT();
    System.out.println("----" +num+ "TABLE---");
    For (int i=1;i<=10; i++){
      System. out.println(num + "X" +i+ "=" +(num*i));
    }
    System.out. prntln("Table Ready");
    sc.close();
  }
}
                       
