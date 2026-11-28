public class Kasir {
    private final StrukPrinter printer = new StrukPrinter();
    private final FileRiwayat riwayat = new FileRiwayat();
    private final EmailSender email = new EmailSender();

    public void checkout(Keranjang keranjang, String pelanggan, String alamatEmail, MetodeBayar metode) {
        int total = keranjang.totalBelanja();
        int bayar = metode.hitungTotalBayar(total);

        printer.cetak(pelanggan, keranjang, metode, total, bayar);

        riwayat.simpan(pelanggan + ";" + keranjang.jumlah() + " buku;" + Rupiah.format(bayar));
        email.kirim(alamatEmail, "Terima kasih " + pelanggan + ", total bayar " + Rupiah.format(bayar));
    }
}