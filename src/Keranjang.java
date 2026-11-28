import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Keranjang {
    private final List<Produk> isi = new ArrayList<>();
    private final List<DapatDikirim> kiriman = new ArrayList<>();
    private final List<DapatDiunduh> unduhan = new ArrayList<>();

    /** Untuk produk yang tidak dikirim dan tidak diunduh. */
    public void tambah(Produk produk) {
        isi.add(produk);
    }

    /** Untuk produk yang punya berat (dikirim lewat kurir). */
    public <T extends Produk & DapatDikirim> void tambahDikirim(T produk) {
        isi.add(produk);
        kiriman.add(produk);
    }

    /** Untuk produk yang bisa diunduh pembeli. */
    public <T extends Produk & DapatDiunduh> void tambahDiunduh(T produk) {
        isi.add(produk);
        unduhan.add(produk);
    }

    public List<Produk> getIsi() {
        return Collections.unmodifiableList(isi);
    }

    public List<DapatDiunduh> getUnduhan() {
        return Collections.unmodifiableList(unduhan);
    }

    public int jumlah() {
        return isi.size();
    }

    public int totalBelanja() {
        int total = 0;
        for (Produk p : isi) {
            total += p.getHargaAkhir();
        }
        return total;
    }

    public int totalBeratGram() {
        int total = 0;
        for (DapatDikirim d : kiriman) {
            total += d.getBeratGram();
        }
        return total;
    }
}