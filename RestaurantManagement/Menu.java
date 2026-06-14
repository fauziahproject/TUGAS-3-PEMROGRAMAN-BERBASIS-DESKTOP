import java.util.ArrayList;
import java.io.*;

/**
 * Kelas Menu untuk mengelola semua item menu dalam restoran.
 * Mengimplementasikan konsep encapsulation dan operasi file (I/O).
 */
public class Menu {
    // Atribut dengan encapsulation
    private ArrayList<MenuItem> daftarMenu;
    private static final String FILE_MENU = "menu.txt";

    /**
     * Constructor - inisialisasi ArrayList dan muat data dari file
     */
    public Menu() {
        daftarMenu = new ArrayList<>();
        muatDariFile(); // Otomatis muat menu dari file saat program dimulai
    }

    /**
     * Menambahkan item baru ke daftar menu.
     * @param item Item menu yang akan ditambahkan
     */
    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
        System.out.println("✓ Item '" + item.getNama() + "' berhasil ditambahkan ke menu!");
        simpanKeFile(); // Simpan ke file setiap kali ada perubahan
    }

    /**
     * Mendapatkan item menu berdasarkan indeks.
     * @param index Indeks item (1-based dari tampilan)
     * @return MenuItem yang diminta
     * @throws MenuItemNotFoundException jika indeks tidak valid
     */
    public MenuItem getItem(int index) throws MenuItemNotFoundException {
        if (index < 1 || index > daftarMenu.size()) {
            throw new MenuItemNotFoundException(index);
        }
        return daftarMenu.get(index - 1);
    }

    /**
     * Mendapatkan jumlah item dalam menu.
     * @return jumlah item
     */
    public int getJumlahItem() {
        return daftarMenu.size();
    }

    /**
     * Mendapatkan seluruh daftar menu.
     * @return ArrayList berisi semua MenuItem
     */
    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }

    /**
     * Menampilkan semua item menu dengan format tabel yang rapi.
     * Menggunakan polymorphism - setiap item memanggil tampilMenu() miliknya.
     */
    public void tampilkanMenu() {
        if (daftarMenu.isEmpty()) {
            System.out.println("⚠ Menu masih kosong. Silakan tambahkan item terlebih dahulu.");
            return;
        }

        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║           🍽  DAFTAR MENU RESTORAN  🍽               ║");
        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.printf("║ %-4s %-20s %-12s %-12s ║\n", "No.", "Nama", "Kategori", "Harga");
        System.out.println("╠══════════════════════════════════════════════════════╣");

        for (int i = 0; i < daftarMenu.size(); i++) {
            MenuItem item = daftarMenu.get(i);
            String hargaStr;
            if (item instanceof Diskon) {
                Diskon d = (Diskon) item;
                hargaStr = String.format("Rp%.0f*", d.getHargaEfektif());
            } else {
                hargaStr = String.format("Rp%.0f", item.getHarga());
            }
            System.out.printf("║ %-4d %-20s %-12s %-12s ║\n",
                    (i + 1), item.getNama(), item.getKategori(), hargaStr);
        }

        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.println("║  * Harga sudah termasuk diskon                       ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
    }

    /**
     * Menampilkan detail lengkap satu item menggunakan tampilMenu() (polymorphism).
     * @param index Indeks item
     * @throws MenuItemNotFoundException jika item tidak ditemukan
     */
    public void tampilDetailItem(int index) throws MenuItemNotFoundException {
        MenuItem item = getItem(index);
        item.tampilMenu(); // Polymorphism: setiap subkelas tampil berbeda
    }

    /**
     * Menyimpan seluruh daftar menu ke file teks (Operasi File).
     */
    public void simpanKeFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_MENU))) {
            for (MenuItem item : daftarMenu) {
                if (item instanceof Makanan) {
                    writer.println(((Makanan) item).toFileString());
                } else if (item instanceof Minuman) {
                    writer.println(((Minuman) item).toFileString());
                } else if (item instanceof Diskon) {
                    writer.println(((Diskon) item).toFileString());
                }
            }
            System.out.println("  [File] Menu berhasil disimpan ke '" + FILE_MENU + "'");
        } catch (IOException e) {
            System.out.println("  [Error] Gagal menyimpan menu: " + e.getMessage());
        }
    }

    /**
     * Memuat daftar menu dari file teks (Operasi File / I/O).
     */
    public void muatDariFile() {
        File file = new File(FILE_MENU);
        if (!file.exists()) {
            System.out.println("  [Info] File menu belum ada, dimulai dengan menu kosong.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_MENU))) {
            String baris;
            int jumlah = 0;
            while ((baris = reader.readLine()) != null) {
                if (baris.trim().isEmpty()) continue;
                String[] bagian = baris.split("\\|");
                try {
                    switch (bagian[0]) {
                        case "MAKANAN":
                            daftarMenu.add(new Makanan(bagian[1], Double.parseDouble(bagian[2]), bagian[3]));
                            jumlah++;
                            break;
                        case "MINUMAN":
                            daftarMenu.add(new Minuman(bagian[1], Double.parseDouble(bagian[2]), bagian[3]));
                            jumlah++;
                            break;
                        case "DISKON":
                            daftarMenu.add(new Diskon(bagian[1], Double.parseDouble(bagian[2]), Double.parseDouble(bagian[3])));
                            jumlah++;
                            break;
                        default:
                            System.out.println("  [Peringatan] Format tidak dikenal: " + baris);
                    }
                } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
                    System.out.println("  [Peringatan] Baris rusak dilewati: " + baris);
                }
            }
            if (jumlah > 0) {
                System.out.println("  [File] " + jumlah + " item menu berhasil dimuat dari '" + FILE_MENU + "'");
            }
        } catch (IOException e) {
            System.out.println("  [Error] Gagal memuat menu: " + e.getMessage());
        }
    }
}
