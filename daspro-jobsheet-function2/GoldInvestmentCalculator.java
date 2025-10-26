import java.util.Scanner;

public class GoldInvestmentCalculator {
    static double calculateRecursive(double principal, int years) {
        if (years == 0) {
            return principal;
        }
        return  (1 + 0.117)*calculateRecursive(principal, years - 1);
    }
    static double calculateIterative(double principal, int years) {
        for (int i = 0; i < years; i++) {
            principal *= (1 + 0.117);
        }
        return principal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah tahun investasi: ");
        int years = sc.nextInt();

        double finalAmountRecursive = calculateRecursive(10000, years);
        System.out.printf("\nJumlah akhir menggunakan rekursif setelah %d tahun: %.2f\n", years, finalAmountRecursive);

        double finalAmountIterative = calculateIterative(10000, years);
        System.out.printf("Jumlah akhir menggunakan iteratif setelah %d tahun: %.2f\n", years, finalAmountIterative);

    }
}
