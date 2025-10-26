//13_Moh.Rafael Abrari;
package quizz;
import java.util.Scanner;
public class quizz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int familyMembers;
        double BPJSContribution, basicSalary, Taxes, netSalary;
        System.out.print("Input the Enter the number of family " );
        familyMembers = input.nextInt();
        System.out.print("Input the Basic Salary Rp " );
        basicSalary = input.nextDouble();

        BPJSContribution = 100000 * familyMembers;
        Taxes = 0.15 * basicSalary;
        netSalary = basicSalary - Taxes - BPJSContribution;
        System.out.println("Net Salary Rp "  + netSalary);


    }
}
