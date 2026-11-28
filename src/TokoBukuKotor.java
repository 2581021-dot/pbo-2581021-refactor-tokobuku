interface Produk {
    String getJudul();
    String getPenulis();
    int getHarga();
    int getBeratGram();      // hanya masuk akal untuk buku cetak
    String linkUnduh();      // hanya masuk akal untuk buku digital & audio
    int getDurasiMenit();    // hanya masuk akal untuk buku audio
}

class Buku implements Produk {
    String jenis;            // "CETAK", "DIGITAL", atau "AUDIO"
    String judul;
    String penulis;
    int harga;
    int beratGram;
    double ukuranMB;
    int durasiMenit;

    Buku(String jenis, String judul, String penulis, int harga,
         int beratGram, double ukuranMB, int durasiMenit) {
        this.jenis = jenis;
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
        this.beratGram = beratGram;
        this.ukuranMB = ukuranMB;
        this.durasiMenit = durasiMenit;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public int getHarga() {
        return harga;
    }

    public int getBeratGram() {
        if (!jenis.equals("CETAK")) {
            throw new UnsupportedOperationException(judul + " tidak punya berat");
        }
        return beratGram;
    }

    public String linkUnduh() {
        String slug = judul.toLowerCase().replace(' ', '-');
        if (jenis.equals("DIGITAL")) {
            return "https://toko.buku/ebook/" + slug;
        } else if (jenis.equals("AUDIO")) {
            return "https://toko.buku/audio/" + slug;
        }
        throw new UnsupportedOperationException(judul + " tidak bisa diunduh");
    }

    public int getDurasiMenit() {
        if (!jenis.equals("AUDIO")) {
            throw new UnsupportedOperationException(judul + " bukan buku audio");
        }
        return durasiMenit;
    }
}

public class TokoBukuKotor {
    public static void main(String[] args) {
        Keranjang keranjang = new Keranjang();
        keranjang.tambah(new Buku("CETAK", "Pemrograman Java", "John Doe", 120000, 750, 0, 0));
        keranjang.tambah(new Buku("CETAK", "Algoritma Dasar", "Jane Smith", 95000, 400, 0, 0));
        keranjang.tambah(new Buku("DIGITAL", "Belajar OOP", "Ani Wijaya", 80000, 0, 12.5, 0));
        keranjang.tambah(new Buku("AUDIO", "Kisah Programmer", "Budi Santoso", 60000, 0, 0, 240));

        Kasir kasir = new Kasir();
        kasir.checkout(keranjang, "Sari", "sari@mail.com", "EWALLET");
    }
}