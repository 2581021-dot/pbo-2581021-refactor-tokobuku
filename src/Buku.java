public abstract class Buku implements Produk {
    private final String jenis;   // sementara, dihapus di commit LSP+ISP
    private final String judul;
    private final String penulis;
    private final int harga;

    protected Buku(String jenis, String judul, String penulis, int harga) {
        this.jenis = jenis;
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
    }

    public String getJenis() {
        return jenis;
    }

    @Override
    public String getJudul() {
        return judul;
    }

    @Override
    public String getPenulis() {
        return penulis;
    }

    @Override
    public int getHarga() {
        return harga;
    }

    @Override
    public int getBeratGram() {
        throw new UnsupportedOperationException(judul + " tidak punya berat");
    }

    @Override
    public String linkUnduh() {
        throw new UnsupportedOperationException(judul + " tidak bisa diunduh");
    }

    @Override
    public int getDurasiMenit() {
        throw new UnsupportedOperationException(judul + " bukan buku audio");
    }

    protected String slug() {
        return judul.toLowerCase().replace(' ', '-');
    }
}