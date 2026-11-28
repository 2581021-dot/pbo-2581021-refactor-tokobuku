public class KalkulatorHarga {

    public int hitungOngkir(Buku b) {
        int kelipatan = (b.getBeratGram() + 499) / 500;
        return kelipatan * 5000;
    }

    public int hargaAkhir(Buku b) {
        switch (b.jenis) {
            case "CETAK":
                return b.getHarga() + hitungOngkir(b);
            case "DIGITAL":
                return b.getHarga() * 80 / 100;
            case "AUDIO":
                return b.getHarga() * 90 / 100;
            default:
                return b.getHarga();
        }
    }

    public String keterangan(Buku b) {
        switch (b.jenis) {
            case "CETAK":
                return b.getBeratGram() + " gram, ongkir " + Rupiah.format(hitungOngkir(b));
            case "DIGITAL":
                return b.ukuranMB + " MB, diskon 20%";
            case "AUDIO":
                return b.getDurasiMenit() + " menit, diskon 10%";
            default:
                return "-";
        }
    }
}
