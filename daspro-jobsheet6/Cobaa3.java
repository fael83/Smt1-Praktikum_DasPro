import java.util.Scanner;

public class Cobaa3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter brand (Converse, Sketcher, Nike): ");
        String brand = input.nextLine();

        System.out.print("Enter category (Slip On, High Top, Woman, Man, Kids, Adult): ");
        String category = input.nextLine();

        System.out.print("Enter size range (36-44): ");
        String size = input.nextLine();

        double price = 0;

        if (brand.equals("Converse")) {
            if (category.equals("Slip On")) {
                if (size.equals("36-40" )) {
                    price = 800000;
                 } else { 
                    System.out.println("Invalid size");
                 }
            } else if (category.equals("High Top")) {
                if (size.equals("40-44")) {
                    price = 1200000;
                } else {
                    System.out.println("Invalid size");
                }
            } else {
                System.out.println("Invalid category");
            }
        } else if (brand.equals("Sketcher")) {
            if (category.equals("Woman")) {
                if (size.equals("36-41")) {
                    price = 1000000;
                } else {
                    System.out.println("Invalid size");
                }
            } else if (category.equals("Man")) {
                if (size.equals("41-44")) {
                    price = 1800000;
                } else {
                    System.out.println("Invalid size");
                }
            } else {
                System.out.println("Invalid category");
            }
        } else if (brand.equals("Nike")) {
            if (category.equals("Kids")) {
                if (size.equals("36-40")) {
                    price = 750000;
                } else {
                    System.out.println("Invalid size");
                }
            } else if (category.equals("Adult")) {
                if (size.equals("40-41")) {
                    price = 1500000;
                } else {
                    System.out.println("Invalid size");
                }
            } else {
                System.out.println("Invalid category");
            }
        } else {
            System.out.println("Invalid brand");
        }

        if (price > 0) {
            System.out.println("Price: Rp " + price);
        } else {
            System.out.println("Invalid input. Please try again.");
        }
    }
}