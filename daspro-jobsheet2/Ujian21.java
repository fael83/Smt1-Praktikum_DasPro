
import java.util.Scanner;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Ujian21 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Calendar tanggal = Calendar.getInstance();
        Calendar bulan = Calendar.getInstance();
        Calendar tahun = Calendar.getInstance();
        int tanggalawal, tanggalakhir, bulanawal, bulanakhir, tahunawal, tahunakhir;
        int selisitanggal, selisihbulan, selisihtahun;
        tanggalawal = tanggal.get(Calendar.YEAR);
        bulanawal = bulan.get(Calendar.MONTH);
        tahunawal = tahun.get(Calendar.DATE);
        tanggalakhir = tanggal.get(Calendar.YEAR);
        bulanakhir = bulan.get(Calendar.MONTH);
        tahunakhir = tahun.get(Calendar.DATE);
        System.out.print("Masukkan tanggal berangkat :");
        tanggalawal = input.nextInt();
        System.out.print("Masukkan bulan berangkat :");
        bulanawal = input.nextInt();
        System.out.print("Masukkan tahun berangkat :");
        tahunawal = input.nextInt();
        System.out.println("tanggal Berangkat :" + tanggalawal + "-" + bulanawal + "-" + tahunawal);

        System.out.print("Masukkan tanggal pulang :");
        tanggalakhir = input.nextInt();
        System.out.print("Masukkan bulan pulang :");
        bulanakhir = input.nextInt();
        System.out.print("Masukkan tahun pulang :");
        tahunakhir = input.nextInt();
        System.out.println("tanggal Berpulang :" + tanggalakhir + "-" + bulanakhir + "-" + tahunakhir);
        int hasilberangkat = System.out.print(tanggalawal + bulanawal + tahunawal);
        hasilberangkat = input.nextInt();
        int hasilberpulang = tanggalakhir + bulanakhir + tahunakhir;
        hasilberpulang = input.nextInt();
        selisihtahun = hasilberangkat - hasilberpulang;


        System.out.println("lama studi exchange anda : " + selisihtahun);
        // int tanggalberangkat21, tahunberangkat21, bulanberangkat21, tanggalPulang21,
        // tahunPulang21, bulanPulang21,
        // jumlahtanggal21, jumlahbulan21, jumlahtahun21;
        // String tglAwal21, tglAkhir21;
        // DateFormat dateAwal21 = new SimpleDateFormat("dd-MM-yyyy");
        // DateFormat dateAkhir21 = new SimpleDateFormat("dd-MM-yyyy");
        // System.out.println("Nama : Nor rahman maulana");
        // System.out.println("NIM : 244107020056");
        // System.out.println("Absen : 21");

        // System.out.print("Masukkan tanggal berangkat :");
        // tanggalberangkat21 = input.nextInt();
        // System.out.print("Masukkan bulan berangkat :");
        // bulanberangkat21 = input.nextInt();
        // System.out.print("Masukkan tahun berangkat :");
        // tahunberangkat21 = input.nextInt();
        // System.out.println("tanggal Keberangkatan : " + tanggalberangkat21 + "-" +
        // bulanberangkat21 + "-" + tahunberangkat21);

        // System.out.print("Masukkan tanggal pulang :");
        // tanggalPulang21 = input.nextInt();
        // System.out.print("Masukkan bulan pulang :");
        // bulanPulang21 = input.nextInt();
        // System.out.print("Masukkan tahun pulang : ");
        // tahunPulang21 = input.nextInt();
        // System.out.print("tanggal kepulangan : " + tanggalPulang21 + "-" +
        // bulanPulang21 + "-" + tahunPulang21);

        // jumlahtanggal21 = tanggalPulang21 - tanggalberangkat21;
        // jumlahbulan21 = bulanPulang21 - bulanberangkat21;
        // jumlahtahun21 = tahunPulang21 - tahunberangkat21;
        // System.out.print("lama studi adcance anda : " + jumlahtanggal21 + " hari " +
        // jumlahbulan21 + " bulan"
        // + tahunPulang21 + " tahun");

    }

}