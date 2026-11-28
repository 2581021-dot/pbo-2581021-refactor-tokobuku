public class TokoBukuSolid {
    public static void main(String[] args) {
        // Composition root: satu-satunya tempat object disusun.
        StrukPrinter printer = new StrukPrinter();
        PenyimpanRiwayat riwayat = new FileRiwayat();
        PengirimNotifikasi notifikasi = new EmailSender();
        Kasir kasir = new Kasir(printer, riwayat, notifikasi);

        Keranjang keranjang = new Keranjang();
        keranjang.tambahDikirim(new BukuCetak("Pemrograman Java", "John Doe", 120000, 750));
        keranjang.tambahDikirim(new BukuCetak("Algoritma Dasar", "Jane Smith", 95000, 400));
        keranjang.tambahDiunduh(new BukuDigital("Belajar OOP", "Ani Wijaya", 80000, 12.5));
        keranjang.tambahDiunduh(new BukuAudio("Kisah Programmer", "Budi Santoso", 60000, 240));

        kasir.checkout(keranjang, "Sari", "sari@mail.com", new EWallet());
    }
}