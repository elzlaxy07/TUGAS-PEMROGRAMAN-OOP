package bank;

import java.util.Scanner;

public class MainBank {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("===== PEMBUATAN REKENING BARU =====");
            System.out.print("Masukkan Nomor Rekening: ");
            String noRekening = scanner.nextLine();
            
            System.out.print("Masukkan Saldo Awal: ");
            double saldo = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Pilih Jenis Rekening (tabungan/giro/deposito): ");
            String jenis = scanner.nextLine().toLowerCase();

            Rekening rekening = switch (jenis) {
                case "tabungan" -> new RekeningTabungan(noRekening, saldo);
                case "giro"     -> new RekeningGiro(noRekening, saldo);
                case "deposito" -> new RekeningDeposito(noRekening, saldo);
                default         -> {
                    System.out.println("Jenis rekening tidak valid. Menggunakan rekening default.");
                    yield new Rekening(noRekening, saldo);
                }
            };

            System.out.println("\n===== INFORMASI REKENING =====");
            rekening.tampilkanInfo();

            double bunga = rekening.hitungBunga();
            System.out.println("Perhitungan Bunga: Rp" + bunga);
        }
    }
}