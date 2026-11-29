import java.util.Scanner;

public class BGVTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== BGV TRACKER ===");
        System.out.println("Employee Name Enter Cheyandi:");
        String name = sc.nextLine();
        
        System.out.println("BGV Status Enter Cheyandi (Completed / Pending / Failed):");
        String status = sc.nextLine().trim();
        
        System.out.println("--- RESULT ---");
        System.out.println("Employee: " + name);
        
        if (status.equalsIgnoreCase("Completed")) {
            System.out.println("Status: GREEN - Ready to Join in Dubai!");
        } else if (status.equalsIgnoreCase("Pending")) {
            System.out.println("Status: YELLOW - Waiting for Documents");
        } else {
            System.out.println("Status: RED - Need to Check");
        }
        sc.close();
    }
}
