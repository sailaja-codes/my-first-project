import java.util. Scannner;

public class GradeCalculator{
  public static void main (String[]arsgs){
    Scanner sc= new Scanner(System.in);
    System.out.println("====Result===");
    System.out.println("enter your marks(0-100)");
    int marks= sc.nextInt();
    System.out.println("---Result----");
    System.out.println("Marks: "+ marks);

    if(marks>=90){
      System.out.println("Grade: A+--- Excellent Sailaja!");
    }
       else if(marks>=75){
         System.out.println("Grade : A---- Super Sailaja!");
       }
        else if(marks>=50){
          System.out.println("Grade :B--- Good Sailaja, will do some hardwork!");
        }
         else if(marks>=35){
           System.out.println("Grade : C-- Just Pass!");
             }
           else{
             System.out.println("Grade: FAIL - No problem will try one more time!");
           }
    sc. close();
  }
}
    
    
    
