public class Payment {
    // Method pertama: Proses pembayaran umum
    public void process(int amount) {
        System.out.println("Memproses pembayaran umum: Rp " + amount);
    }

    // Overloading Requirement: Method dengan parameter tambahan (promoCode)
    public void process(int amount, String promoCode) {
        System.out.println("Memproses pembayaran: Rp " + amount + " dengan diskon kode [" + promoCode + "]");
    }
}