/**
 * Kelas Minuman sebagai subkelas dari MenuItem.
 * Mengimplementasikan konsep inheritance dan polymorphism.
 */
public class Minuman extends MenuItem {
    // Atribut tambahan khusus minuman
    private String jenisMinuman; // misalnya: "Dingin", "Panas", "Jus", dll.

    /**
     * Constructor untuk Minuman
     * @param nama Nama minuman
     * @param harga Harga minuman
     * @param jenisMinuman Jenis minuman
     */
    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "Minuman"); // memanggil constructor superclass
        this.jenisMinuman = jenisMinuman;
    }

    // Getter dan Setter
    public String getJenisMinuman() { return jenisMinuman; }
    public void setJenisMinuman(String jenisMinuman) { this.jenisMinuman = jenisMinuman; }

    /**
     * Implementasi metode abstrak tampilMenu() dari superclass.
     * Menerapkan polymorphism - tampilan khusus untuk minuman.
     */
    @Override
    public void tampilMenu() {
        System.out.println("+-----------------------------------------+");
        System.out.println("| [MINUMAN]                               |");
        System.out.printf("| Nama       : %-27s|\n", getNama());
        System.out.printf("| Jenis      : %-27s|\n", jenisMinuman);
        System.out.printf("| Harga      : Rp %-24.0f|\n", getHarga());
        System.out.printf("| Kategori   : %-27s|\n", getKategori());
        System.out.println("+-----------------------------------------+");
    }

    /**
     * Mengubah objek Minuman menjadi format string untuk disimpan ke file.
     */
    public String toFileString() {
        return "MINUMAN|" + getNama() + "|" + getHarga() + "|" + jenisMinuman;
    }
}
