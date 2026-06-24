package app.logic;

import app.data.Buku;
import app.data.DatabaseBuku;
import app.data.Kategori;

import java.util.List;
import java.util.Optional;

/**
 * Layanan utama yang mengenkapsulasi seluruh logika bisnis toko buku:
 * manajemen stok, kalkulasi diskon, hitung total, dan validasi.
 */
public class LayananBuku {

    private final DatabaseBuku db;

    public LayananBuku() {
        this.db = DatabaseBuku.getInstance();
    }

    // ── Manajemen Buku ───────────────────────────────────────────────────────

    public void tambahBuku(Buku buku) {
        db.tambahBuku(buku);
    }

    public boolean perbaruiBuku(Buku buku) {
        return db.perbaruiBuku(buku);
    }

    public boolean hapusBuku(String isbn) {
        return db.hapusBuku(isbn);
    }

    public Optional<Buku> cariBerdasarkanIsbn(String isbn) {
        return db.cariBerdasarkanIsbn(isbn);
    }

    public List<Buku> cariBerdasarkanJudul(String kata) {
        return db.cariBerdasarkanJudul(kata);
    }

    public List<Buku> cariBerdasarkanPenulis(String kata) {
        return db.cariBerdasarkanPenulis(kata);
    }

    public List<Buku> cariBerdasarkanKategori(Kategori kategori) {
        return db.cariBerdasarkanKategori(kategori);
    }

    public List<Buku> semuaBuku() {
        return db.semuaBuku();
    }

    // ── Logika Diskon ────────────────────────────────────────────────────────

    /**
     * Menghitung persentase diskon berdasarkan jumlah pembelian:
     *   >= 10 eksemplar → 20%
     *   >= 5  eksemplar → 10%
     *   >= 3  eksemplar →  5%
     *   < 3   eksemplar →  0%
     */
    public double hitungDiskon(int jumlah) {
        if (jumlah >= 10) return 20.0;
        if (jumlah >= 5)  return 10.0;
        if (jumlah >= 3)  return  5.0;
        return 0.0;
    }

    /**
     * Menghitung total harga setelah diskon.
     */
    public double hitungTotal(double hargaSatuan, int jumlah) {
        double subtotal    = hargaSatuan * jumlah;
        double diskonPersen = hitungDiskon(jumlah);
        return subtotal * (1 - diskonPersen / 100.0);
    }

    // ── Validasi Stok ────────────────────────────────────────────────────────

    /**
     * Memeriksa apakah stok mencukupi untuk pembelian.
     */
    public boolean stokCukup(String isbn, int jumlahDiminta) {
        return db.cariBerdasarkanIsbn(isbn)
                 .map(b -> b.getStok() >= jumlahDiminta)
                 .orElse(false);
    }

    /**
     * Memproses transaksi pembelian: validasi stok → kurangi stok → kembalikan struk.
     *
     * @throws IllegalArgumentException jika buku tidak ditemukan atau stok tidak cukup.
     */
    public HasilTransaksi prosesPembelian(String isbn, int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah pembelian harus lebih dari 0.");
        }

        Buku buku = db.cariBerdasarkanIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Buku dengan ISBN '" + isbn + "' tidak ditemukan."));

        if (buku.getStok() < jumlah) {
            throw new IllegalStateException(
                String.format("Stok tidak cukup. Tersedia: %d, Diminta: %d", buku.getStok(), jumlah));
        }

        buku.setStok(buku.getStok() - jumlah);

        double diskon = hitungDiskon(jumlah);
        double total  = hitungTotal(buku.getHarga(), jumlah);

        return new HasilTransaksi(isbn, buku.getJudul(), jumlah, buku.getHarga(), diskon, total);
    }

    // ── Laporan ──────────────────────────────────────────────────────────────

    /**
     * Mengembalikan daftar buku dengan stok habis (stok == 0).
     */
    public List<Buku> bukuStokHabis() {
        return db.semuaBuku().stream()
                .filter(b -> b.getStok() == 0)
                .toList();
    }

    /**
     * Mengembalikan daftar buku dengan stok kritis (stok > 0 dan <= batas).
     */
    public List<Buku> bukuStokKritis(int batas) {
        return db.semuaBuku().stream()
                .filter(b -> b.getStok() > 0 && b.getStok() <= batas)
                .toList();
    }

    /**
     * Menghitung total nilai inventaris (harga × stok untuk setiap buku).
     */
    public double totalNilaiInventaris() {
        return db.semuaBuku().stream()
                .mapToDouble(b -> b.getHarga() * b.getStok())
                .sum();
    }
}