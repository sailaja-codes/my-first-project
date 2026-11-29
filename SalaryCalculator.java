import java.util.Scanner;

public class SlaryCalculator{
  public static void main(String[] args){
    Scanner sc= new Scanner(System.in);

  System.out.println("==Dubai Salary Calculator===");
    System.out.println("what is your Slary?( tell in AED): ");
    double aed = sc.nextDouble();

    // 1 AED = 25.26 INR
    double inr = aed*25.26;

  System.out.println("===Result==");
  System.out.println("Dubai Salary:" +aed+" AED");
  System.out.println("Salary in India:" +inr+ "Rupees");
  System.out.println("Super Sailaja u will settle in Dubai!");

    sc.close();
  }
}
    
    
