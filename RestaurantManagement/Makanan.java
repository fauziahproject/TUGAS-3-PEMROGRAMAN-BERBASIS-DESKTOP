/**
 * Kelas Makanan sebagai subkelas dari MenuItem.
 * Mengimplementasikan konsep inheritance dan polymorphism.
 */
public class Makanan extends MenuItem {
    // Atribut tambahan khusus makanan
    private String jenisMakanan; // misalnya: "Nasi", "Mie", "Roti", dll.

    /**
     * Constructor untuk Makanan
     * @param nama Nama makanan
     * @param harga Harga makanan
     * @param jenisMakanan Jenis makanan
     */
    public Makanan(String nama, double harga, String jenisMakanan) {
        super(nama, harga, "Makanan"); // memanggil constructor superclass
        this.jenisMakanan = jenisMakanan;
    }

    // Getter dan Setter
    public String getJenisMakanan() { return jenisMakanan; }
    public void setJenisMakanan(String jenisMakanan) { this.jenisMakanan = jenisMakanan; }

    /**
     * Implementasi metode abstrak tampilMenu() dari superclass.
     * Menerapkan polymorphism - tampilan khusus untuk makanan.
     */
    @Override
    public void tampilMenu() {
        System.out.println("+-----------------------------------------+");
        System.out.println("| [MAKANAN]                               |");
        System.out.printf("| Nama       : %-27s|\n", getNama());
        System.out.printf("| Jenis      : %-27s|\n", jenisMakanan);
        System.out.printf("| Harga      : Rp %-24.0f|\n", getHarga());
        System.out.printf("| Kategori   : %-27s|\n", getKategori());
        System.out.println("+-----------------------------------------+");
    }

    /**
     * Mengubah objek Makanan menjadi format string untuk disimpan ke file.
     */
    public String toFileString() {
        return "MAKANAN|" + getNama() + "|" + getHarga() + "|" + jenisMakanan;
    }
}
