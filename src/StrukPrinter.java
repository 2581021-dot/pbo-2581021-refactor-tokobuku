public class StrukPrinter {
    private final KalkulatorHarga harga;
    private final KalkulatorBayar pembayaran;

    public StrukPrinter(KalkulatorHarga harga, KalkulatorBayar pembayaran) {
        this.harga = harga;
        this.pembayaran = pembayaran;
    }

    public void cetak(String pelanggan, Keranjang keranjang, String metode, int total, int bayar) {
        System.out.println("================ STRUK =================");
        System.out.println("Pelanggan : " + pelanggan);
        for (Buku b : keranjang.getIsi()) {
            System.out.println(b.getJudul() + " (" + b.getPenulis() + ")");
            System.out.println("  Harga       : " + Rupiah.format(b.getHarga()));
            System.out.println("  Keterangan  : " + harga.keterangan(b));
            System.out.println("  Harga akhir : " + Rupiah.format(harga.hargaAkhir(b)));
        }
        System.out.println("-----------------------------------------");
        System.out.println("Total belanja : " + Rupiah.format(total));
        System.out.println("Metode bayar  : " + pembayaran.namaMetode(metode));
        System.out.println("Total bayar   : " + Rupiah.format(bayar));
        System.out.println("Berat kiriman : " + keranjang.totalBeratGram() + " gram");

        System.out.println("-------------- LINK UNDUH ---------------");
        for (Buku b : keranjang.getIsi()) {
            if (!b.jenis.equals("CETAK")) {
                System.out.println(b.linkUnduh());
            }
        }
        System.out.println("-----------------------------------------");
    }
}