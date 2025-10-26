import java.util.Scanner;

public class TagihanListrik {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            double bill = 1500.0, electricityBill, totalBill;

            System.out.print("Enter total electricity usage: ");
            electricityBill = input.nextDouble();
            totalBill = bill * electricityBill;
            System.out.println("Your total bill tariff " + totalBill);
            boolean checking1 = electricityBill > 500;
            boolean checking2 = electricityBill < 500;

            System.out.println("Your electricity usage more than 500 kWh: " + checking1);
            System.out.println("Your electricity usage more than 500 kWh: " + checking2);

        }
    }