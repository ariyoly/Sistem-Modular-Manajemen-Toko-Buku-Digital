package app.data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Simulasi database internal yang menyimpan koleksi buku di memori.
 * Kelas ini bersifat singleton agar satu instansi dipakai oleh seluruh modul.
 */
public class DatabaseBuku {

    private static DatabaseBuku instance;
    private final List<Buku> koleksi = new ArrayList<>();

    private DatabaseBuku() {
        seedData();
    }

    /** Mengembalikan satu-satunya instansi DatabaseBuku (Singleton). */
    public static DatabaseBuku getInstance() {
        if (instance == null) {
            instance = new DatabaseBuku();
        }
        return instance;
    }

    // ── CRUD ─────────────────────────────────────────────────────────────────

    /**
     * Menambahkan buku baru. Melempar exception jika ISBN sudah ada.
     */
    public void tambahBuku(Buku buku) {
        if (buku == null) throw new IllegalArgumentException("Buku tidak boleh null.");
        if (cariBerdasarkanIsbn(buku.getIsbn()).isPresent()) {
            throw new IllegalStateException("Buku dengan ISBN " + buku.getIsbn() + " sudah ada.");
        }
        koleksi.add(buku);
    }

    /**
     * Memperbarui data buku yang sudah ada berdasarkan ISBN.
     */
    public boolean perbaruiBuku(Buku bukuBaru) {
        Optional<Buku> existing = cariBerdasarkanIsbn(bukuBaru.getIsbn());
        if (existing.isEmpty()) return false;
        Buku b = existing.get();
        b.setJudul(bukuBaru.getJudul());
        b.setPenulis(bukuBaru.getPenulis());
        b.setKategori(bukuBaru.getKategori());
        b.setHarga(bukuBaru.getHarga());
        b.setStok(bukuBaru.getStok());
        return true;
    }

    /**
     * Menghapus buku berdasarkan ISBN.
     */
    public boolean hapusBuku(String isbn) {
        return koleksi.removeIf(b -> b.getIsbn().equalsIgnoreCase(isbn));
    }

    // ── Pencarian ────────────────────────────────────────────────────────────

    public Optional<Buku> cariBerdasarkanIsbn(String isbn) {
        return koleksi.stream()
                .filter(b -> b.getIsbn().equalsIgnoreCase(isbn))
                .findFirst();
    }

    public List<Buku> cariBerdasarkanJudul(String kata) {
        String lower = kata.toLowerCase();
        return koleksi.stream()
                .filter(b -> b.getJudul().toLowerCase().contains(lower))
                .toList();
    }

    public List<Buku> cariBerdasarkanPenulis(String kata) {
        String lower = kata.toLowerCase();
        return koleksi.stream()
                .filter(b -> b.getPenulis().toLowerCase().contains(lower))
                .toList();
    }

    public List<Buku> cariBerdasarkanKategori(Kategori kategori) {
        return koleksi.stream()
                .filter(b -> b.getKategori() == kategori)
                .toList();
    }

    /** Mengembalikan seluruh koleksi buku (tidak dapat dimodifikasi). */
    public List<Buku> semuaBuku() {
        return Collections.unmodifiableList(koleksi);
    }

    /** Mengembalikan jumlah buku dalam database. */
    public int jumlahBuku() {
        return koleksi.size();
    }

    // ── Seed Data ────────────────────────────────────────────────────────────

    private void seedData() {
        koleksi.add(new Buku("978-602-001", "Laskar Pelangi",         "Andrea Hirata",    Kategori.FIKSI,      85_000, 42));
        koleksi.add(new Buku("978-602-002", "Bumi Manusia",           "Pramoedya A. T.",  Kategori.FIKSI,      95_000, 30));
        koleksi.add(new Buku("978-602-003", "Sapiens",                "Yuval Noah Harari",Kategori.SEJARAH,   120_000, 25));
        koleksi.add(new Buku("978-602-004", "Atomic Habits",          "James Clear",      Kategori.BISNIS,    110_000, 50));
        koleksi.add(new Buku("978-602-005", "Clean Code",             "Robert C. Martin", Kategori.SAINS,     130_000, 18));
        koleksi.add(new Buku("978-602-006", "Filosofi Teras",         "Henry Manampiring",Kategori.NON_FIKSI,  78_000, 35));
        koleksi.add(new Buku("978-602-007", "The Psychology of Money","Morgan Housel",    Kategori.BISNIS,    105_000,  0));
        koleksi.add(new Buku("978-602-008", "Dune",                   "Frank Herbert",    Kategori.FIKSI,     115_000, 12));
    }
}