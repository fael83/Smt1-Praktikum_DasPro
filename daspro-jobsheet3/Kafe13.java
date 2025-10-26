import java.util.Scanner;

    public class Kafe13 {
    
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            boolean keanggotann;
            int jmlKopi, jmlTeh, jmlRoti;
            double hargaKopi = 12000.0, hargaTeh = 7000.0, hargaRoti = 20000.0;
            float diskon = 10 / 100f;

            System.out.print("Masukkan keanggotann (true/false): ");
            keanggotann = input.nextBoolean();
            System.out.print("Masukkan jumlah pembelian kopi: ");
            jmlKopi = input.nextInt();
            System.out.print("Masukkan jumlah pembelian teh: ");
            jmlTeh = input.nextInt();
            System.out.print("Masukkan jumlah pembelian roti: ");
            jmlRoti = input.nextInt();

            double totalHarga = (jmlKopi * hargaKopi) + (jmlTeh * hargaTeh) + (jmlRoti * hargaRoti);

            byte nominalByte = (byte) totalHarga;
            
            double nominalBayar = totalHarga - (diskon * totalHarga);

            int nominalInt = (int) nominalBayar;

            System.out.println("Keanggotaan pelanggan: " + keanggotann);
            System.out.println("Item pembelian " + jmlKopi + " Kopi, " + jmlTeh + " teh, " + jmlRoti + " roti");
            System.out.println("Nominal bayar (double) Rp " + nominalBayar);
            System.out.println("Nominal Bayar (setelah cast ke int) Rp " + nominalInt);
            System.out.println("Total harga (double) Rp " + totalHarga);
            System.out.println("Total harga (setelah cast byte) Rp " + nominalByte);

            
        }
    }
