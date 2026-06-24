package app.logic;

/**
 * Merepresentasikan ringkasan hasil transaksi pembelian.
 */
public class HasilTransaksi {

    private final String isbn;
    private final String judulBuku;
    private final int jumlahBeli;
    private final double hargaSatuan;
    private final double diskonPersen;
    private final double totalSetelahDiskon;

    public HasilTransaksi(String isbn, String judulBuku, int jumlahBeli,
                          double hargaSatuan, double diskonPersen, double totalSetelahDiskon) {
        this.isbn               = isbn;
        this.judulBuku          = judulBuku;
        this.jumlahBeli         = jumlahBeli;
        this.hargaSatuan        = hargaSatuan;
        this.diskonPersen       = diskonPersen;
        this.totalSetelahDiskon = totalSetelahDiskon;
    }

    public String getIsbn()                  { return isbn; }
    public String getJudulBuku()             { return judulBuku; }
    public int getJumlahBeli()               { return jumlahBeli; }
    public double getHargaSatuan()           { return hargaSatuan; }
    public double getDiskonPersen()          { return diskonPersen; }
    public double getTotalSetelahDiskon()    { return totalSetelahDiskon; }
    public double getTotalSebelumDiskon()    { return hargaSatuan * jumlahBeli; }
    public double getNilaiDiskon()           { return getTotalSebelumDiskon() - totalSetelahDiskon; }

    @Override
    public String toString() {
        return String.format(
            "=== STRUK PEMBELIAN ===%n" +
            "Buku       : %s (%s)%n" +
            "Jumlah     : %d eksemplar%n" +
            "Harga/buku : Rp%.2f%n" +
            "Diskon     : %.0f%%%n" +
            "Potongan   : Rp%.2f%n" +
            "──────────────────────%n" +
            "TOTAL      : Rp%.2f%n",
            judulBuku, isbn, jumlahBeli, hargaSatuan,
            diskonPersen, getNilaiDiskon(), totalSetelahDiskon
        );
    }
}