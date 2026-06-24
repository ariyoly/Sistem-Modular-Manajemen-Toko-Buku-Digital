package app.data;

/**
 * Kelas entitas yang merepresentasikan sebuah buku dalam sistem.
 */
public class Buku {

    private String isbn;
    private String judul;
    private String penulis;
    private Kategori kategori;
    private double harga;
    private int stok;

    public Buku(String isbn, String judul, String penulis, Kategori kategori, double harga, int stok) {
        if (isbn == null || isbn.isBlank())  throw new IllegalArgumentException("ISBN tidak boleh kosong.");
        if (judul == null || judul.isBlank()) throw new IllegalArgumentException("Judul tidak boleh kosong.");
        if (penulis == null || penulis.isBlank()) throw new IllegalArgumentException("Penulis tidak boleh kosong.");
        if (harga < 0) throw new IllegalArgumentException("Harga tidak boleh negatif.");
        if (stok < 0)  throw new IllegalArgumentException("Stok tidak boleh negatif.");

        this.isbn     = isbn.trim();
        this.judul    = judul.trim();
        this.penulis  = penulis.trim();
        this.kategori = (kategori != null) ? kategori : Kategori.LAINNYA;
        this.harga    = harga;
        this.stok     = stok;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    public String getIsbn()       { return isbn; }
    public String getJudul()      { return judul; }
    public String getPenulis()    { return penulis; }
    public Kategori getKategori() { return kategori; }
    public double getHarga()      { return harga; }
    public int getStok()          { return stok; }

    // ── Setters ──────────────────────────────────────────────────────────────

    public void setJudul(String judul) {
        if (judul == null || judul.isBlank()) throw new IllegalArgumentException("Judul tidak boleh kosong.");
        this.judul = judul.trim();
    }

    public void setPenulis(String penulis) {
        if (penulis == null || penulis.isBlank()) throw new IllegalArgumentException("Penulis tidak boleh kosong.");
        this.penulis = penulis.trim();
    }

    public void setKategori(Kategori kategori) {
        this.kategori = (kategori != null) ? kategori : Kategori.LAINNYA;
    }

    public void setHarga(double harga) {
        if (harga < 0) throw new IllegalArgumentException("Harga tidak boleh negatif.");
        this.harga = harga;
    }

    public void setStok(int stok) {
        if (stok < 0) throw new IllegalArgumentException("Stok tidak boleh negatif.");
        this.stok = stok;
    }

    // ── Utility ──────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return String.format("[%s] %s oleh %s | Kategori: %s | Harga: Rp%.2f | Stok: %d",
                isbn, judul, penulis, kategori, harga, stok);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Buku)) return false;
        return this.isbn.equalsIgnoreCase(((Buku) obj).isbn);
    }

    @Override
    public int hashCode() {
        return isbn.toLowerCase().hashCode();
    }
}