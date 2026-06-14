/**
 * Kelas abstrak MenuItem sebagai kelas dasar untuk semua item menu restoran.
 * Mengimplementasikan konsep abstraksi (abstract class).
 */
public abstract class MenuItem {
    // Atribut dengan encapsulation (private)
    private String nama;
    private double harga;
    private String kategori;

    /**
     * Constructor untuk MenuItem
     * @param nama Nama item menu
     * @param harga Harga item menu
     * @param kategori Kategori item menu
     */
    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Getter dan Setter (Encapsulation)
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    /**
     * Metode abstrak yang harus diimplementasikan oleh subkelas.
     * Menerapkan konsep abstraksi dan polymorphism.
     */
    public abstract void tampilMenu();

    /**
     * Metode untuk mendapatkan harga efektif (dapat di-override subkelas Diskon).
     * @return harga efektif item
     */
    public double getHargaEfektif() {
        return harga;
    }

    /**
     * Representasi string dasar dari item menu.
     */
    @Override
    public String toString() {
        return String.format("%-20s | Rp %10.0f | %s", nama, harga, kategori);
    }
}
