package eas;

import java.io.PrintStream;
import java.util.Scanner;

public class EAS {

    static int totalPemasukan = 0;
    static String[] produk = {"Foundation", "Pelembab", "Lipstik", "Bedak", "BodyLotion"};
    static int[] harga = {150000, 120000, 50000, 35000, 20000};
    static int[] jumlahTerjual = new int[produk.length];  // Array untuk menyimpan jumlah penjualan tiap barang

    public static void main(String[] args) {
        //Aqela Minahus Mawla Susanto 24082010243
        Scanner sc = new Scanner(System.in);
        int pilih1 = 0;

        while (pilih1 != 4) {
            System.out.println("\n===============================");
            System.out.println("");
            System.out.println("1. Kasir");
            System.out.println("2. Admin");
            System.out.println("3. Owner");
            System.out.println("4. Exit");
            System.out.print("Pilih = ");
            pilih1 = sc.nextInt();

            switch (pilih1) {
                case 1:
                    kasirMenu(sc);
                    break;
                case 2:
                    //adminMenu(sc);
                    break;
                case 3:
                    // ownerMenu();
                    break;
                case 4:
                    System.out.println("Terima kasih sudah mengunjungi!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid, silakan coba lagi.");
            }
        }
    }

    // Kasir: menangani transaksi pembelian
    public static void kasirMenu(Scanner sc) {
        System.out.println("\n========== Menu Kasir ==========");
        int totalBiaya = 0;
        boolean tambahBarang;

        do {
            System.out.println("");
            System.out.println("~Daftar Produk~");
            for (int i = 0; i < produk.length; i++) {
                System.out.printf("%-3d %-15s Rp%,10d%n", (i + 1), produk[i], harga[i]);
            }
            System.out.println("---------------------------------");

            System.out.print("~ Nomor produk: ");
            int item = sc.nextInt() - 1;

            if (item >= 0 && item < produk.length) {
                System.out.print("~ Jumlah      : ");
                int jumlah = sc.nextInt();
                int subtotal = harga[item] * jumlah;
                totalBiaya += subtotal;

                // Tambahkan jumlah terjual
                jumlahTerjual[item] += jumlah;
                System.out.println("---------------------------------");
                System.out.println("Subtotal " + produk[item] + ": " + subtotal);
            } else {
                System.out.println("Nomor produk tidak valid.");
            }

            System.out.print("Ingin membeli produk lain? (true/false): ");
            tambahBarang = sc.nextBoolean();
            System.out.println("---------------------------------");

        } while (tambahBarang);

        totalPemasukan += totalBiaya;
        System.out.println("Total: Rp" + totalBiaya);

        System.out.print("Bayar: Rp");
        int bayar = sc.nextInt();

        if (bayar >= totalBiaya) {

            System.out.println("Kembali: Rp" + (bayar - totalBiaya));
            System.out.println("");

            System.out.println("TERIMA KASIH SUDAH BERBELANJA !!");
        } else {
            System.out.println("Uang Anda kurang. Silakan coba lagi.");
        }
    }
    
}

  


