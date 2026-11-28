public class BukuDigital extends Buku implements DapatDiunduh {
    private static final int DISKON_PERSEN = 20;

    private final double ukuranMB;

    public BukuDigital(String judul, String penulis, int harga, double ukuranMB) {
        super(judul, penulis, harga);
        this.ukuranMB = ukuranMB;
    }

    @Override
    public String linkUnduh() {
        return "https://toko.buku/ebook/" + slug();
    }

    @Override
    public int getHargaAkhir() {
        return getHarga() * (100 - DISKON_PERSEN) / 100;
    }

    @Override
    public String getKeterangan() {
        return ukuranMB + " MB, diskon " + DISKON_PERSEN + "%";
    }
}