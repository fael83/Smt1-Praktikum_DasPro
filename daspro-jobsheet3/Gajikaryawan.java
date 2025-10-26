import java.util.Scanner;
    
    public class Gajikaryawan {
    
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int hourWorked, hourlyWage;
            double bonus, taxes, basicSalary, totalSalaryBeforTax, finalSalary;

            System.out.print("Input the number of hours worked: ");
            hourWorked = input.nextInt();
            System.out.print("Input the hourly wage: ");
            hourlyWage = input.nextInt();
            basicSalary = hourWorked * hourlyWage;
            bonus = basicSalary * 0.10;
            totalSalaryBeforTax = basicSalary + bonus;
            taxes = totalSalaryBeforTax * 0.05;
            finalSalary = totalSalaryBeforTax - taxes;

            System.out.println("The final monthly salary after including the bonus and tax is Rp " + finalSalary);
        }
    }
