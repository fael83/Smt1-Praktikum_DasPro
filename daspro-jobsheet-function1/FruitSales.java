import java.util.Scanner;
public class FruitSales {
        static int sales[] [] = new int [5][7];
        static String fruits []={"Apple","Orange","Grape","Kiwi","Guava"};
        static void fruitSales(){
            System.out.println("======================");
            System.out.println("Input Fruit Sales Data.");
            Scanner sc =new Scanner(System.in);
            for(int i = 0; i < sales.length; i++){
                for (int j = 0; j < sales[1].length; j++){
                    System.out.print("Input sales for " + fruits[i] + " on day " + (j+1) + ": ");
                    sales[i][j]= sc.nextInt();
                }
            }
            System.out.println();
            return;
        }
        static void displayAllFruit(){
            System.out.println("===========================");
            System.out.println("Display All Fruit Data Sold.");
            System.out.print("\t");
            for (int i = 0; i < sales[1].length; i++){
                System.out.print("Day" +(i+1)+ "\t");
            }
            System.out.println();
            for (int i = 0; i < sales.length; i++){
                System.out.print(fruits[i] +"\t");
                for (int j = 0; j < sales[1].length; j++){
                    System.out.print(sales[i][j] +"\t");
                }
                System.out.println();
            }
            System.out.println();
            return;
        }
        static void biggestFruitSold(){
            System.out.println("=========================================================");
            int a = 0;
            int maxNum = 0;
            for (int i=0; i<sales[1].length;i++){   
                int jumlah = 0;
                for (int j =0; j < sales.length;j++){
                    jumlah+=sales[j][i];
                }
                if (jumlah > maxNum) {
                    maxNum = jumlah;
                    a = (i+1);
                }
            }
            System.out.println("The most sales are on the day " + a + " with as many sales as " + maxNum);
            System.out.println();
            return;
        }
        static void bestSelling(){
            System.out.println("===============================");
            System.out.println("Best Selling Fruit in Each Day.");
            String bestFruit= " ";
            int maxNum=0;
            for (int i = 0; i < sales[1].length; i++){
                int jumlah=0;
                System.out.print("Day " + (i+1) + ": " );
                for (int j = 0; j<sales.length;j++){
                    if (sales[j][i] > jumlah) {
                        jumlah = sales[j][i];
                        bestFruit = fruits[j];
                    }
                }
                System.out.print(bestFruit + " (" + jumlah + " fruit)");
                System.out.println();
            }
            return;
        }
        public static void main(String[] args) {
            fruitSales();
            displayAllFruit();
            biggestFruitSold();
            bestSelling();
        }
}
