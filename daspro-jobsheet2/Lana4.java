import java.util.Scanner;

public class Lana4 {
    public static void main(String[] args) {
        Scanner  sc = new Scanner (System.in);
        int diagram;
        int side;
        int radius;
        double Area_square;
        int Area_circulas;
        double Area_unused;
        
        System.out.println("diagram: " + 150);
        diagram = sc.nextInt();
        System.out.println("75m:" + 75);
        side = sc.nextInt();
        System.out.println("radius :" + diagram / 2);
        radius = sc.nextInt();
        System.out.println("Area_square" + 75 * 75);
        Area_square = sc.nextDouble();
        System.out.println("Area_circulas:" + 3.14 * 75 * 75);
        Area_circulas = sc.nextInt();
        
        Area_unused = Area_circulas - Area_square;
        
        System.out.println("Area swimming pool " + Area_square);
        System.out.println("Not used " + Area_unused);

    }
}