public class Kasir {
    private final KalkulatorHarga harga = new KalkulatorHarga();
    private final KalkulatorBayar pembayaran = new KalkulatorBayar();
    private final StrukPrinter printer = new StrukPrinter(harga, pembayaran);
    private final FileRiwayat riwayat = new FileRiwayat();
    private final EmailSender email = new EmailSender();

    public void checkout(Keranjang keranjang, String pelanggan, String alamatEmail, String metode) {
        int total = 0;
        for (Buku b : keranjang.getIsi()) {
            total += harga.hargaAkhir(b);
        }
        int bayar = pembayaran.totalBayar(metode, total);

        printer.cetak(pelanggan, keranjang, metode, total, bayar);

        riwayat.simpan(pelanggan + ";" + keranjang.jumlah() + " buku;" + Rupiah.format(bayar));
        email.kirim(alamatEmail, "Terima kasih " + pelanggan + ", total bayar " + Rupiah.format(bayar));
    }
}
