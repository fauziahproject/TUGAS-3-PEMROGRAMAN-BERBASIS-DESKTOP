/**
 * Kelas Diskon sebagai subkelas dari MenuItem.
 * Mengimplementasikan konsep inheritance, polymorphism, dan override metode.
 * Kelas ini digunakan untuk menerapkan diskon khusus pada menu tertentu.
 */
public class Diskon extends MenuItem {
    // Atribut tambahan khusus diskon
    private double diskon; // persentase diskon (0-100)

    /**
     * Constructor untuk Diskon
     * @param nama Nama item yang mendapat diskon
     * @param harga Harga asli sebelum diskon
     * @param diskon Persentase diskon (0-100)
     */
    public Diskon(String nama, double harga, double diskon) {
        super(nama, harga, "Diskon");
        if (diskon < 0 || diskon > 100) {
            throw new IllegalArgumentException("Persentase diskon harus antara 0 dan 100.");
        }
        this.diskon = diskon;
    }

    // Getter dan Setter
    public double getDiskon() { return diskon; }
    public void setDiskon(double diskon) {
        if (diskon < 0 || diskon > 100) {
            throw new IllegalArgumentException("Persentase diskon harus antara 0 dan 100.");
        }
        this.diskon = diskon;
    }

    /**
     * Override getHargaEfektif() untuk menghitung harga setelah diskon.
     * @return harga setelah diskon diterapkan
     */
    @Override
    public double getHargaEfektif() {
        return getHarga() * (1 - diskon / 100.0);
    }

    /**
     * Implementasi metode abstrak tampilMenu() dari superclass.
     * Menerapkan polymorphism - tampilan khusus untuk item diskon.
     */
    @Override
    public void tampilMenu() {
        System.out.println("+-----------------------------------------+");
        System.out.println("| [PROMO DISKON]                          |");
        System.out.printf("| Nama         : %-25s|\n", getNama());
        System.out.printf("| Harga Asli   : Rp %-22.0f|\n", getHarga());
        System.out.printf("| Diskon       : %-25s|\n", (int)diskon + "%");
        System.out.printf("| Harga Promo  : Rp %-22.0f|\n", getHargaEfektif());
        System.out.printf("| Hemat        : Rp %-22.0f|\n", getHarga() - getHargaEfektif());
        System.out.println("+-----------------------------------------+");
    }

    /**
     * Mengubah objek Diskon menjadi format string untuk disimpan ke file.
     */
    public String toFileString() {
        return "DISKON|" + getNama() + "|" + getHarga() + "|" + diskon;
    }
}
