import java.util.Scanner;

public class CinemaTicketSales {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int TICKET_PRICE = 50000;
        int totalTickets = 0;
        double totalSales = 0;
        
        while (true) {
            System.out.print("Enter number of tickets (0 to finish): ");
            int tickets = scanner.nextInt();
            
            // Check for program termination
            if (tickets == 0) {
                break;
            }
            
            // Input validation for negative numbers
            if (tickets < 0) {
                System.out.println("Invalid input! Please enter a positive number.");
                continue;
            }
            
            // Calculate price with discount
            double price = tickets * TICKET_PRICE;
            if (tickets > 10) {
                price = price * 0.85; // 15% discount
            } else if (tickets > 4) {
                price = price * 0.90; // 10% discount
            }
            
            // Update totals
            totalTickets += tickets;
            totalSales += price;
            
            // Display transaction summary
            System.out.println("Number of tickets: " + tickets);
            System.out.println("Total price: Rp " + String.format("%,.0f", price));
            System.out.println();
        }
        
        // Display final summary
        System.out.println("\n=== Daily Sales Summary ===");
        System.out.println("Total tickets sold: " + totalTickets);
        System.out.println("Total sales: Rp " + String.format("%,.0f", totalSales));
        
        scanner.close();
    }
}