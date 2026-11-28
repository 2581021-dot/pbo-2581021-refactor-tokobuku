public class StrukPrinter {

    public void cetak(String pelanggan, Keranjang keranjang, MetodeBayar metode, int total, int bayar) {
        System.out.println("================ STRUK =================");
        System.out.println("Pelanggan : " + pelanggan);
        for (Buku b : keranjang.getIsi()) {
            System.out.println(b.getJudul() + " (" + b.getPenulis() + ")");
            System.out.println("  Harga       : " + Rupiah.format(b.getHarga()));
            System.out.println("  Keterangan  : " + b.getKeterangan());
            System.out.println("  Harga akhir : " + Rupiah.format(b.getHargaAkhir()));
        }
        System.out.println("-----------------------------------------");
        System.out.println("Total belanja : " + Rupiah.format(total));
        System.out.println("Metode bayar  : " + metode.getNama());
        System.out.println("Total bayar   : " + Rupiah.format(bayar));
        System.out.println("Berat kiriman : " + keranjang.totalBeratGram() + " gram");

        System.out.println("-------------- LINK UNDUH ---------------");
        for (Buku b : keranjang.getIsi()) {
            if (!b.getJenis().equals("CETAK")) {
                System.out.println(b.linkUnduh());
            }
        }
        System.out.println("-----------------------------------------");
    }
}