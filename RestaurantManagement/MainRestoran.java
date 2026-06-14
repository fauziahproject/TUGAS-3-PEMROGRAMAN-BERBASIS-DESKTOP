import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Kelas utama program Manajemen Restoran.
 * Mengimplementasikan semua konsep OOP: abstraksi, inheritance, encapsulation,
 * polymorphism, exception handling, I/O, dan operasi file.
 *
 * Tugas Praktik 3 - Pemrograman Berbasis Objek
 */
public class MainRestoran {

    private static Menu menu = new Menu();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        tampilkanSplash();
        boolean jalan = true;

        while (jalan) {
            tampilkanMenuUtama();
            int pilihan = bacaIntInput("Pilih menu (1-7): ");

            switch (pilihan) {
                case 1:
                    tambahItemMenu();
                    break;
                case 2:
                    menu.tampilkanMenu();
                    break;
                case 3:
                    proseskanPesanan();
                    break;
                case 4:
                    muatStrukTersimpan();
                    break;
                case 5:
                    tampilkanDetailMenu();
                    break;
                case 6:
                    menu.simpanKeFile();
                    System.out.println("✓ Data menu disimpan ulang ke file.");
                    break;
                case 7:
                    System.out.println("\n👋 Terima kasih telah menggunakan Sistem Manajemen Restoran!");
                    System.out.println("   Sampai jumpa kembali! 🍽");
                    jalan = false;
                    break;
                default:
                    System.out.println("⚠ Pilihan tidak valid! Masukkan angka 1-7.");
            }
        }
        scanner.close();
    }

    /**
     * Menampilkan splash screen saat program dimulai.
     */
    private static void tampilkanSplash() {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║                                                      ║");
        System.out.println("║     🍽  SISTEM MANAJEMEN RESTORAN  🍽                ║");
        System.out.println("║          Tugas Praktik 3 - PBO                       ║");
        System.out.println("║                                                      ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println();
    }

    /**
     * Menampilkan menu utama program.
     */
    private static void tampilkanMenuUtama() {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║        MENU UTAMA            ║");
        System.out.println("╠══════════════════════════════╣");
        System.out.println("║  1. Tambah Item Menu         ║");
        System.out.println("║  2. Tampilkan Menu Restoran  ║");
        System.out.println("║  3. Buat Pesanan Pelanggan   ║");
        System.out.println("║  4. Muat Struk Tersimpan     ║");
        System.out.println("║  5. Detail Item Menu         ║");
        System.out.println("║  6. Simpan Menu ke File      ║");
        System.out.println("║  7. Keluar                   ║");
        System.out.println("╚══════════════════════════════╝");
    }

    /**
     * Proses penambahan item baru ke menu (Makanan, Minuman, atau Diskon).
     * Menggunakan struktur keputusan (switch) dan pengecualian (exception).
     */
    private static void tambahItemMenu() {
        System.out.println("\n-- TAMBAH ITEM MENU --");
        System.out.println("Jenis item:");
        System.out.println("  1. Makanan");
        System.out.println("  2. Minuman");
        System.out.println("  3. Diskon / Promo");

        int jenis = bacaIntInput("Pilih jenis (1-3): ");

        System.out.print("Nama item   : ");
        String nama = scanner.nextLine().trim();
        if (nama.isEmpty()) {
            System.out.println("⚠ Nama tidak boleh kosong!");
            return;
        }

        double harga = bacaDoubleInput("Harga (Rp)  : ");
        if (harga <= 0) {
            System.out.println("⚠ Harga harus lebih dari 0!");
            return;
        }

        try {
            switch (jenis) {
                case 1:
                    System.out.print("Jenis makanan (cth: Nasi, Mie, Roti): ");
                    String jenisMakanan = scanner.nextLine().trim();
                    menu.tambahItem(new Makanan(nama, harga, jenisMakanan));
                    break;
                case 2:
                    System.out.print("Jenis minuman (cth: Panas, Dingin, Jus): ");
                    String jenisMinuman = scanner.nextLine().trim();
                    menu.tambahItem(new Minuman(nama, harga, jenisMinuman));
                    break;
                case 3:
                    double diskon = bacaDoubleInput("Diskon (%)  : ");
                    menu.tambahItem(new Diskon(nama, harga, diskon));
                    break;
                default:
                    System.out.println("⚠ Jenis item tidak valid!");
            }
        } catch (IllegalArgumentException e) {
            // Exception handling: menangani nilai diskon yang tidak valid
            System.out.println("⚠ Input tidak valid: " + e.getMessage());
        }
    }

    /**
     * Memproses pemesanan dari pelanggan.
     * Menggunakan ArrayList, exception handling, dan pengulangan.
     */
    private static void proseskanPesanan() {
        if (menu.getJumlahItem() == 0) {
            System.out.println("⚠ Menu masih kosong! Tambahkan item terlebih dahulu.");
            return;
        }

        System.out.println("\n-- PEMESANAN PELANGGAN --");
        System.out.print("Nama pelanggan: ");
        String namaPelanggan = scanner.nextLine().trim();
        if (namaPelanggan.isEmpty()) namaPelanggan = "Pelanggan";

        Pesanan pesanan = new Pesanan(namaPelanggan);
        boolean pesanTerus = true;

        System.out.println("\n  Daftar menu tersedia:");
        menu.tampilkanMenu();

        // Struktur pengulangan untuk menambah item ke pesanan
        while (pesanTerus) {
            System.out.println("\n  -- Item Pesanan --");
            System.out.println("  1. Tambah item ke pesanan");
            System.out.println("  2. Selesai memesan");

            int opsi = bacaIntInput("  Pilih (1/2): ");

            if (opsi == 1) {
                int nomorItem = bacaIntInput("  Nomor item yang dipesan: ");
                int jumlah = bacaIntInput("  Jumlah porsi/gelas     : ");

                if (jumlah <= 0) {
                    System.out.println("  ⚠ Jumlah harus lebih dari 0!");
                    continue;
                }

                try {
                    // Exception handling: menangkap MenuItemNotFoundException
                    MenuItem item = menu.getItem(nomorItem);
                    pesanan.tambahItem(item, jumlah);
                } catch (MenuItemNotFoundException e) {
                    System.out.println("  ⚠ " + e.getMessage());
                }
            } else if (opsi == 2) {
                pesanTerus = false;
            } else {
                System.out.println("  ⚠ Pilihan tidak valid!");
            }
        }

        if (pesanan.isEmpty()) {
            System.out.println("⚠ Tidak ada item yang dipesan, pesanan dibatalkan.");
            return;
        }

        // Tampilkan dan simpan struk pesanan
        pesanan.tampilStruk();
        pesanan.simpanStruk();
    }

    /**
     * Memuat dan menampilkan struk pesanan dari file yang tersimpan.
     */
    private static void muatStrukTersimpan() {
        System.out.println("\n-- MUAT STRUK TERSIMPAN --");
        int idPesanan = bacaIntInput("Masukkan No. Pesanan yang ingin dimuat: ");
        Pesanan.muatStrukDariFile(idPesanan);
    }

    /**
     * Menampilkan detail lengkap satu item menu menggunakan tampilMenu() (polymorphism).
     */
    private static void tampilkanDetailMenu() {
        if (menu.getJumlahItem() == 0) {
            System.out.println("⚠ Menu masih kosong!");
            return;
        }
        menu.tampilkanMenu();
        int nomor = bacaIntInput("Masukkan nomor item untuk detail: ");
        try {
            menu.tampilDetailItem(nomor); // Polymorphism: tampilMenu() subkelas dipanggil
        } catch (MenuItemNotFoundException e) {
            System.out.println("⚠ " + e.getMessage());
        }
    }

    /**
     * Helper method untuk membaca input integer dengan exception handling.
     * @param prompt Pesan yang ditampilkan ke pengguna
     * @return nilai integer yang dimasukkan, atau -1 jika tidak valid
     */
    private static int bacaIntInput(String prompt) {
        System.out.print(prompt);
        try {
            int nilai = scanner.nextInt();
            scanner.nextLine(); // membersihkan buffer
            return nilai;
        } catch (InputMismatchException e) {
            // Exception handling: menangani input non-angka
            scanner.nextLine(); // membersihkan buffer
            System.out.println("⚠ Input harus berupa angka!");
            return -1;
        }
    }

    /**
     * Helper method untuk membaca input double dengan exception handling.
     * @param prompt Pesan yang ditampilkan ke pengguna
     * @return nilai double yang dimasukkan, atau -1 jika tidak valid
     */
    private static double bacaDoubleInput(String prompt) {
        System.out.print(prompt);
        try {
            double nilai = scanner.nextDouble();
            scanner.nextLine(); // membersihkan buffer
            return nilai;
        } catch (InputMismatchException e) {
            // Exception handling: menangani input non-angka
            scanner.nextLine(); // membersihkan buffer
            System.out.println("⚠ Input harus berupa angka!");
            return -1;
        }
    }
}
