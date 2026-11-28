import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Keranjang {
    private final List<Buku> isi = new ArrayList<>();

    public void tambah(Buku buku) {
        isi.add(buku);
    }

    public List<Buku> getIsi() {
        return Collections.unmodifiableList(isi);
    }

    public int jumlah() {
        return isi.size();
    }

    public int totalBelanja() {
        int total = 0;
        for (Buku b : isi) {
            total += b.getHargaAkhir();
        }
        return total;
    }

    public int totalBeratGram() {
        int total = 0;
        for (Buku b : isi) {
            if (b.getJenis().equals("CETAK")) {
                total += b.getBeratGram();
            }
        }
        return total;
    }
}