public class BukuAudio extends Buku {
    private static final int DISKON_PERSEN = 10;

    private final int durasiMenit;

    public BukuAudio(String judul, String penulis, int harga, int durasiMenit) {
        super("AUDIO", judul, penulis, harga);
        this.durasiMenit = durasiMenit;
    }

    @Override
    public String linkUnduh() {
        return "https://toko.buku/audio/" + slug();
    }

    @Override
    public int getDurasiMenit() {
        return durasiMenit;
    }

    @Override
    public int getHargaAkhir() {
        return getHarga() * (100 - DISKON_PERSEN) / 100;
    }

    @Override
    public String getKeterangan() {
        return durasiMenit + " menit, diskon " + DISKON_PERSEN + "%";
    }
}