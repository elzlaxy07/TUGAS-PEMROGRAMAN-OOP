package bank;

import java.util.Scanner;

public class MainBank {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("===== PEMBUATAN REKENING BARU =====");
        System.out.print("Masukkan Nomor Rekening: ");
        String noRekening = scanner.nextLine();
        
        System.out.print("Masukkan Saldo Awal: ");
        double saldo = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Pilih Jenis Rekening (tabungan/giro/deposito): ");
        String jenis = scanner.nextLine().toLowerCase();

        Rekening rekening;
        if (jenis.equals("tabungan")) {
            rekening = new RekeningTabungan(noRekening, saldo);
        } else if (jenis.equals("giro")) {
            rekening = new RekeningGiro(noRekening, saldo);
        } else if (jenis.equals("deposito")) {
            rekening = new RekeningDeposito(noRekening, saldo);
        } else {
            System.out.println("Jenis rekening tidak valid. Menggunakan rekening default.");
            rekening = new Rekening(noRekening, saldo);
        }

        System.out.println("\n===== INFORMASI REKENING =====");
        rekening.tampilkanInfo();

        double bunga = rekening.hitungBunga();
        System.out.println("Perhitungan Bunga: Rp" + bunga);
    }
}
