import java.util.ArrayList;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Kelas Pesanan untuk mencatat dan mengelola pesanan pelanggan.
 * Mengimplementasikan konsep encapsulation dan operasi file.
 */
public class Pesanan {
    // Atribut dengan encapsulation
    private String namaPelanggan;
    private ArrayList<MenuItem> itemDipesan;
    private ArrayList<Integer> jumlahItem;
    private LocalDateTime waktuPesan;
    private static int nomorPesanan = 0;
    private int idPesanan;

    /**
     * Constructor untuk Pesanan baru
     * @param namaPelanggan Nama pelanggan yang memesan
     */
    public Pesanan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
        this.itemDipesan = new ArrayList<>();
        this.jumlahItem = new ArrayList<>();
        this.waktuPesan = LocalDateTime.now();
        nomorPesanan++;
        this.idPesanan = nomorPesanan;
    }

    // Getter
    public String getNamaPelanggan() { return namaPelanggan; }
    public ArrayList<MenuItem> getItemDipesan() { return itemDipesan; }
    public int getIdPesanan() { return idPesanan; }

    /**
     * Menambahkan item ke pesanan
     * @param item Item yang dipesan
     * @param jumlah Jumlah item yang dipesan
     */
    public void tambahItem(MenuItem item, int jumlah) {
        // Cek apakah item sudah ada dalam pesanan
        for (int i = 0; i < itemDipesan.size(); i++) {
            if (itemDipesan.get(i).getNama().equals(item.getNama())) {
                jumlahItem.set(i, jumlahItem.get(i) + jumlah);
                System.out.println("✓ Jumlah '" + item.getNama() + "' diperbarui menjadi " + jumlahItem.get(i) + " porsi.");
                return;
            }
        }
        itemDipesan.add(item);
        jumlahItem.add(jumlah);
        System.out.println("✓ '" + item.getNama() + "' x" + jumlah + " ditambahkan ke pesanan.");
    }

    /**
     * Menghitung total biaya pesanan dengan memperhitungkan diskon.
     * @return total biaya
     */
    public double hitungTotal() {
        double total = 0;
        for (int i = 0; i < itemDipesan.size(); i++) {
            MenuItem item = itemDipesan.get(i);
            // Menggunakan getHargaEfektif() - polymorphism: Diskon override metode ini
            total += item.getHargaEfektif() * jumlahItem.get(i);
        }
        return total;
    }

    /**
     * Mengecek apakah pesanan kosong.
     * @return true jika kosong
     */
    public boolean isEmpty() {
        return itemDipesan.isEmpty();
    }

    /**
     * Menampilkan struk pesanan pelanggan dengan format yang rapi.
     */
    public void tampilStruk() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║              🧾 STRUK PESANAN RESTORAN 🧾            ║");
        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.printf("║  No. Pesanan : %-37d║\n", idPesanan);
        System.out.printf("║  Pelanggan   : %-37s║\n", namaPelanggan);
        System.out.printf("║  Waktu       : %-37s║\n", waktuPesan.format(formatter));
        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.printf("║  %-22s %5s %10s %10s ║\n", "Item", "Qty", "Harga", "Subtotal");
        System.out.println("╠══════════════════════════════════════════════════════╣");

        for (int i = 0; i < itemDipesan.size(); i++) {
            MenuItem item = itemDipesan.get(i);
            int qty = jumlahItem.get(i);
            double hargaSatuan = item.getHargaEfektif();
            double subtotal = hargaSatuan * qty;

            System.out.printf("║  %-22s %5d %10.0f %10.0f ║\n",
                    item.getNama(), qty, hargaSatuan, subtotal);

            // Tampilkan keterangan diskon jika ada
            if (item instanceof Diskon) {
                Diskon d = (Diskon) item;
                System.out.printf("║    (Diskon %.0f%% dari Rp%.0f)%-22s║\n",
                        d.getDiskon(), d.getHarga(), "");
            }
        }

        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.printf("║  %-38s %13.0f ║\n", "TOTAL PEMBAYARAN :", hitungTotal());
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println("          Terima kasih telah berkunjung! 😊");
    }

    /**
     * Menyimpan struk pesanan ke file teks (Operasi File).
     */
    public void simpanStruk() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String namaFile = "struk_pesanan_" + idPesanan + ".txt";

        try (PrintWriter writer = new PrintWriter(new FileWriter(namaFile))) {
            writer.println("=======================================================");
            writer.println("            STRUK PESANAN RESTORAN");
            writer.println("=======================================================");
            writer.println("No. Pesanan : " + idPesanan);
            writer.println("Pelanggan   : " + namaPelanggan);
            writer.println("Waktu       : " + waktuPesan.format(formatter));
            writer.println("-------------------------------------------------------");
            writer.printf("%-22s %5s %10s %10s\n", "Item", "Qty", "Harga", "Subtotal");
            writer.println("-------------------------------------------------------");

            for (int i = 0; i < itemDipesan.size(); i++) {
                MenuItem item = itemDipesan.get(i);
                int qty = jumlahItem.get(i);
                double hargaSatuan = item.getHargaEfektif();
                double subtotal = hargaSatuan * qty;

                writer.printf("%-22s %5d %10.0f %10.0f\n",
                        item.getNama(), qty, hargaSatuan, subtotal);
                if (item instanceof Diskon) {
                    Diskon d = (Diskon) item;
                    writer.printf("  (Diskon %.0f%% dari Rp%.0f)\n", d.getDiskon(), d.getHarga());
                }
            }

            writer.println("-------------------------------------------------------");
            writer.printf("%-38s %13.0f\n", "TOTAL PEMBAYARAN :", hitungTotal());
            writer.println("=======================================================");
            writer.println("       Terima kasih telah berkunjung!");

            System.out.println("✓ Struk berhasil disimpan ke file '" + namaFile + "'");
        } catch (IOException e) {
            System.out.println("[Error] Gagal menyimpan struk: " + e.getMessage());
        }
    }

    /**
     * Memuat dan menampilkan struk dari file yang tersimpan.
     * @param idPesananTarget ID pesanan yang ingin dimuat
     */
    public static void muatStrukDariFile(int idPesananTarget) {
        String namaFile = "struk_pesanan_" + idPesananTarget + ".txt";
        File file = new File(namaFile);

        if (!file.exists()) {
            System.out.println("[Error] File struk pesanan #" + idPesananTarget + " tidak ditemukan.");
            return;
        }

        System.out.println("\n--- Isi File Struk Pesanan #" + idPesananTarget + " ---");
        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                System.out.println(baris);
            }
        } catch (IOException e) {
            System.out.println("[Error] Gagal membaca struk: " + e.getMessage());
        }
    }
}
