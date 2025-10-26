import java.util.Scanner;

public class Lana3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int length;
        int width;
        int perimeter;
        
        length = input.nextInt();
        width = input.nextInt();
        perimeter = 2 * (length + width);
        System.out.println(perimeter);
        }
}
