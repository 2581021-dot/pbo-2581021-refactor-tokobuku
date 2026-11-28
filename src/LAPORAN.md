Laporan Refactor Toko Buku (SOLID)

Nama : Romasi Purba

NIM  : 2581201

Program kasir `TokoBukuKotor.java` sudah berjalan benar, tetapi desainnya melanggar kelima prinsip SOLID. Saya me-refactor program itu tanpa mengubah keluarannya. Setelah setiap commit, keluaran program saya bandingkan dengan keluaran awal dan hasilnya selalu identik.

## Struktur hasil akhir

| Berkas | Peran |
|---|---|
| `Produk`, `DapatDikirim`, `DapatDiunduh` | interface: kontrak umum produk, dan dua role terpisah |
| `Buku` (abstract), `BukuCetak`, `BukuDigital`, `BukuAudio` | jenis buku, masing-masing tahu harga akhir dan keterangannya sendiri |
| `MetodeBayar`, `Tunai`, `Transfer`, `EWallet` | strategi pembayaran |
| `Keranjang` | menyimpan isi belanja dan menghitung total |
| `StrukPrinter` | mencetak struk |
| `PenyimpanRiwayat` + `FileRiwayat`, `PengirimNotifikasi` + `EmailSender` | abstraksi dan implementasi riwayat serta notifikasi |
| `Kasir` | mengatur alur checkout |
| `Rupiah` | format angka ke rupiah |
| `TokoBukuSolid` | `main`, satu-satunya tempat menyusun object |

## S — Single Responsibility Principle

**(a) Kode awal yang melanggar**

```java
class Toko {
    ArrayList<Buku> keranjang = new ArrayList<>();
    EmailSender email = new EmailSender();
    FileRiwayat riwayat = new FileRiwayat();

    int hitungOngkir(Buku b) { ... }
    int hargaAkhir(Buku b) { ... }
    String keterangan(Buku b) { ... }
    String namaMetode(String metode) { ... }
    int totalBayar(String metode, int totalBelanja) { ... }
    void checkout(String pelanggan, String alamatEmail, String metode) {
        System.out.println("================ STRUK =================");
        ...
        riwayat.simpan(...);
        email.kirim(...);
    }
    String formatRupiah(int angka) { ... }
}
```

**(b) Masalahnya**

Class `Toko` mengurus terlalu banyak hal sekaligus: menyimpan keranjang, menghitung ongkir dan diskon, menghitung biaya metode bayar, mencetak struk, memformat rupiah, menyimpan riwayat, dan mengirim email. Akibatnya ada banyak alasan untuk mengubah class ini. Mengganti tampilan struk, aturan diskon, atau cara format rupiah sama-sama berarti membuka `Toko`, dan setiap perubahan berisiko merusak bagian lain yang tidak ada hubungannya.

**(c) Perbaikan**

Tanggung jawab dipisah menjadi `Keranjang` (isi dan total belanja), `StrukPrinter` (cetak struk), `Rupiah` (format angka), dan `Kasir` (mengatur urutan checkout). Perhitungan harga pindah ke class buku, perhitungan biaya pembayaran pindah ke `MetodeBayar` (lihat bagian O). Riwayat dan email tetap di class masing-masing. Sekarang setiap class hanya punya satu alasan untuk berubah.

## O — Open/Closed Principle

**(a) Kode awal yang melanggar**

```java
int hargaAkhir(Buku b) {
    switch (b.jenis) {
        case "CETAK":
            return b.getHarga() + hitungOngkir(b);
        case "DIGITAL":
            return b.getHarga() * 80 / 100;
        case "AUDIO":
            return b.getHarga() * 90 / 100;
        ...
```

```java
int totalBayar(String metode, int totalBelanja) {
    if (metode.equals("TUNAI")) {
        ...
    } else if (metode.equals("TRANSFER")) {
        ...
    } else if (metode.equals("EWALLET")) {
```

**(b) Masalahnya**

Setiap kali toko menambah jenis buku (misalnya buku langganan) atau metode bayar baru (misalnya kartu kredit), saya harus mengedit `hargaAkhir`, `keterangan`, `namaMetode`, dan `totalBayar`, padahal keempatnya sudah berjalan benar. Kode lama dibuka lagi untuk fitur baru, jadi kode itu tidak tertutup untuk modifikasi. Kalau satu `switch` terlewat, program diam-diam memakai cabang `default` yang salah. Selain itu `jenis` dan `metode` berupa `String` bebas, sehingga salah ketik tidak ketahuan saat kompilasi.

**(c) Perbaikan**

- `Buku` menjadi abstract class. `BukuCetak`, `BukuDigital`, dan `BukuAudio` masing-masing mengimplementasikan `getHargaAkhir()` dan `getKeterangan()` sendiri.
- `MetodeBayar` menjadi interface dengan `getNama()` dan `hitungTotalBayar()`. Implementasinya `Tunai`, `Transfer`, dan `EWallet`.

Jenis buku atau metode bayar baru cukup ditambah sebagai class baru, tanpa mengubah `Keranjang`, `StrukPrinter`, maupun `Kasir`.

## L — Liskov Substitution Principle

**(a) Kode awal yang melanggar**

```java
public int getBeratGram() {
    if (!jenis.equals("CETAK")) {
        throw new UnsupportedOperationException(judul + " tidak punya berat");
    }
    return beratGram;
}
...
throw new UnsupportedOperationException(judul + " tidak bisa diunduh");
...
throw new UnsupportedOperationException(judul + " bukan buku audio");
```

**(b) Masalahnya**

`Buku` berjanji lewat interface `Produk` bahwa semua produk punya berat, bisa diunduh, dan punya durasi. Janji itu dilanggar sendiri saat program berjalan: buku digital dipanggil `getBeratGram()` lalu melempar exception. Pemakai `Produk` tidak bisa mempercayai tipe yang ia pegang dan terpaksa mengecek `jenis` dulu sebelum memanggil. Itu berarti subtipe tidak bisa menggantikan tipe induknya dengan aman.

**(c) Perbaikan**

Tidak ada lagi method yang berpura-pura bisa dipanggil. `BukuDigital` dan `BukuAudio` tidak punya `getBeratGram()`, dan `BukuCetak` tidak punya `linkUnduh()`. Setiap method yang dijanjikan sebuah tipe benar-benar bisa dijalankan oleh semua subtipenya, sehingga `UnsupportedOperationException` hilang seluruhnya. Perbaikan ini bergantung pada pemecahan interface di bagian I.

## I — Interface Segregation Principle

**(a) Kode awal yang melanggar**

```java
interface Produk {
    String getJudul();
    String getPenulis();
    int getHarga();
    int getBeratGram();      // hanya masuk akal untuk buku cetak
    String linkUnduh();      // hanya masuk akal untuk buku digital & audio
    int getDurasiMenit();    // hanya masuk akal untuk buku audio
}
```

**(b) Masalahnya**

Interface `Produk` terlalu gemuk. Setiap class yang mengimplementasikannya dipaksa menyediakan method yang tidak relevan dengannya. Komentar di sebelah method itu sendiri sudah mengakui bahwa tidak semua method cocok untuk semua buku. Class-class tersebut akhirnya mengisi method yang tidak relevan dengan `throw`, dan itulah sumber pelanggaran L di atas.

**(c) Perbaikan**

`Produk` sekarang hanya berisi hal yang berlaku untuk semua produk: judul, penulis, harga, harga akhir, dan keterangan. Dua interface role baru memisahkan sisanya:

- `DapatDikirim` berisi `getBeratGram()`, diimplementasikan `BukuCetak`.
- `DapatDiunduh` berisi `linkUnduh()`, diimplementasikan `BukuDigital` dan `BukuAudio`.

`Keranjang` memakai role ini lewat `tambahDikirim(...)` dan `tambahDiunduh(...)`, sehingga total berat hanya dihitung dari produk yang memang `DapatDikirim`, dan daftar link hanya berisi produk yang `DapatDiunduh`. Durasi hanya dimiliki `BukuAudio` sebagai method biasa.

## D — Dependency Inversion Principle

**(a) Kode awal yang melanggar**

```java
class Toko {
    ...
    EmailSender email = new EmailSender();
    FileRiwayat riwayat = new FileRiwayat();
```

**(b) Masalahnya**

`Toko` (class tingkat tinggi yang mengatur alur checkout) membuat sendiri class tingkat rendah `EmailSender` dan `FileRiwayat`. Konsekuensinya, `Toko` terikat ke satu cara konkret mengirim notifikasi dan menyimpan riwayat. Kalau besok notifikasi diganti WhatsApp atau riwayat disimpan ke database, `Toko` harus diubah. Class ini juga tidak bisa diuji tanpa benar-benar menjalankan email dan penyimpanan file.

**(c) Perbaikan**

- `PenyimpanRiwayat` dan `PengirimNotifikasi` adalah interface. `FileRiwayat` dan `EmailSender` mengimplementasikannya.
- `Kasir` menerima `StrukPrinter`, `PenyimpanRiwayat`, dan `PengirimNotifikasi` lewat constructor. Tipe parameter riwayat dan notifikasi adalah interface.
- Hanya `main` di `TokoBukuSolid` yang memanggil `new` untuk class-class itu. `Kasir` tidak pernah tahu class konkret yang dipakainya.

## Bagian yang tidak perlu diberi abstraksi (YAGNI/KISS)

Beberapa bagian sengaja saya biarkan tanpa abstraksi. `Rupiah` cukup berupa class utilitas dengan satu method `static`, karena format rupiah hanya satu dan tidak punya variasi. `StrukPrinter` tetap class biasa tanpa interface, karena struk hanya dicetak ke layar dan belum ada kebutuhan format lain seperti PDF atau thermal printer. Kalau kebutuhan itu muncul, interface bisa dibuat saat itu juga. Saya juga tidak membuat interface khusus untuk durasi (misalnya `DapatDiputar`), sebab hanya `BukuAudio` yang punya durasi dan tidak ada kode yang perlu memperlakukan "yang punya durasi" secara umum. Tidak ada pula `BukuFactory`, dan angka diskon cukup berupa konstanta di class masing-masing, bukan file konfigurasi. Menambahkan semua itu hanya memperbanyak class tanpa ada perubahan nyata yang diantisipasi. Satu catatan trade-off: `Keranjang` punya method `tambahDikirim` dan `tambahDiunduh` yang harus dipilih pemanggil sesuai role produknya. Itu lebih sederhana daripada pola visitor, dan kompiler tetap menolak produk yang tidak punya role-nya.