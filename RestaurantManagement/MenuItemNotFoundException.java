/**
 * Custom Exception untuk menangani kasus item menu tidak ditemukan.
 * Mengimplementasikan konsep Exception Handling.
 */
public class MenuItemNotFoundException extends Exception {
    
    /**
     * Constructor dengan pesan error
     * @param pesan Pesan error yang akan ditampilkan
     */
    public MenuItemNotFoundException(String pesan) {
        super(pesan);
    }

    /**
     * Constructor dengan nomor item yang tidak ditemukan
     * @param nomorItem Nomor item yang dicari
     */
    public MenuItemNotFoundException(int nomorItem) {
        super("Item menu nomor " + nomorItem + " tidak ditemukan dalam daftar menu!");
    }
}
