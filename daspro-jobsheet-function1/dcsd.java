import java.util.Scanner;

public class dcsd {
    static void generateEvenNumbers(){
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                System.out.print(i + ", ");
            }
        }
    }
    public static void main(String[] args) {
        System.out.println("Series of even numbers between 1-100.");
        generateEvenNumbers();
    }
}
