public class MainGateway {
    public static void main(String[] args) {
        // Membuat Array bertipe Payment (Superclass)
        Payment[] listPembayaran = new Payment[2];
        
        // --- PROSES UPCASTING ---
        // Objek EWallet dan CreditCard disimpan dalam referensi Payment
        listPembayaran[0] = new EWallet(); 
        listPembayaran[1] = new CreditCard();

        System.out.println("--- Menjalankan Polimorfisme ---");
        
        for (Payment p : listPembayaran) {
            // Memanggil method yang sudah diseragamkan (Polimorfisme)
            p.process(100000);

            // Pengecekan wujud asli menggunakan instanceof
            if (p instanceof EWallet) {
                // --- PROSES DOWNCASTING ---
                // Mengembalikan referensi ke EWallet untuk akses method khusus inputPin()
                EWallet dompet = (EWallet) p; 
                dompet.inputPin();
            }
            System.out.println("--------------------------------");
        }
    }
}