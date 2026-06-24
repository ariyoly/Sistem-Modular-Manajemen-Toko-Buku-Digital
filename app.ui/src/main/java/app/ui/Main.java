package app.ui;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import app.data.Buku;
import app.data.Kategori;
import app.logic.HasilTransaksi;
import app.logic.LayananBuku;

/**
    MUCHAMMAD ARI AIDIL 20233500865
    ARIYOLY CHRISTIAN PUTRA 202333500847
    RAYI RIDHO PANGESTU 202333500866
 */
public class Main {

    private static final LayananBuku layanan = new LayananBuku();
    private static final Scanner scanner    = new Scanner(System.in);

    public static void main(String[] args) {
        ConsoleHelper.header("SISTEM MANAJEMEN TOKO BUKU DIGITAL");
        System.out.println();

        boolean berjalan = true;
        while (berjalan) {
            tampilkanMenuUtama();
            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1":
                    menuLihatSemuaBuku();
                    break;
                case "2":
                    menuCariBuku();
                    break;
                case "3":
                    menuTambahBuku();
                    break;
                case "4":
                    menuPerbaruiBuku();
                    break;
                case "5":
                    menuHapusBuku();
                    break;
                case "6":
                    menuBeli();
                    break;
                case "7":
                    menuLaporan();
                    break;
                case "0":
                    System.out.println();
                    ConsoleHelper.sukses("Terima kasih telah menggunakan Toko Buku Digital. Sampai jumpa!");
                    System.out.println();
                    berjalan = false;
                    break;
                default:
                    ConsoleHelper.error("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
    }

    // ── Menu Utama ───────────────────────────────────────────────────────────

    private static void tampilkanMenuUtama() {
        System.out.println();
        ConsoleHelper.garisPemisah();
        System.out.println(ConsoleHelper.BOLD + "  MENU UTAMA" + ConsoleHelper.RESET);
        ConsoleHelper.garisPemisah();
        System.out.println("  [1] Lihat Semua Buku");
        System.out.println("  [2] Cari Buku");
        System.out.println("  [3] Tambah Buku Baru");
        System.out.println("  [4] Perbarui Data Buku");
        System.out.println("  [5] Hapus Buku");
        System.out.println("  [6] Beli Buku");
        System.out.println("  [7] Laporan Inventaris");
        System.out.println("  [0] Keluar");
        ConsoleHelper.garisPemisah();
        System.out.print("  Pilihan Anda: ");
    }

    // ── 1. Lihat Semua Buku ──────────────────────────────────────────────────

    private static void menuLihatSemuaBuku() {
        ConsoleHelper.subHeader("DAFTAR SEMUA BUKU");
        ConsoleHelper.cetakTabelBuku(layanan.semuaBuku());
    }

    // ── 2. Cari Buku ─────────────────────────────────────────────────────────

    private static void menuCariBuku() {
        ConsoleHelper.subHeader("CARI BUKU");
        System.out.println("  [1] Cari berdasarkan ISBN");
        System.out.println("  [2] Cari berdasarkan Judul");
        System.out.println("  [3] Cari berdasarkan Penulis");
        System.out.println("  [4] Cari berdasarkan Kategori");
        System.out.print("  Pilihan: ");
        String pilihan = scanner.nextLine().trim();

        switch (pilihan) {
            case "1":
                System.out.print("  Masukkan ISBN: ");
                String isbn = scanner.nextLine().trim();
                Optional<Buku> hasil = layanan.cariBerdasarkanIsbn(isbn);
                if (hasil.isPresent()) {
                    ConsoleHelper.cetakTabelBuku(List.of(hasil.get()));
                } else {
                    ConsoleHelper.error("Buku dengan ISBN '" + isbn + "' tidak ditemukan.");
                }
                break;
            case "2":
                System.out.print("  Masukkan kata kunci judul: ");
                List<Buku> hasil2 = layanan.cariBerdasarkanJudul(scanner.nextLine().trim());
                ConsoleHelper.cetakTabelBuku(hasil2);
                break;
            case "3":
                System.out.print("  Masukkan nama penulis: ");
                List<Buku> hasil3 = layanan.cariBerdasarkanPenulis(scanner.nextLine().trim());
                ConsoleHelper.cetakTabelBuku(hasil3);
                break;
            case "4":
                Kategori kat = pilihKategori();
                if (kat != null) ConsoleHelper.cetakTabelBuku(layanan.cariBerdasarkanKategori(kat));
                break;
            default:
                ConsoleHelper.error("Pilihan tidak valid.");
        }
    }

    // ── 3. Tambah Buku ───────────────────────────────────────────────────────

    private static void menuTambahBuku() {
        ConsoleHelper.subHeader("TAMBAH BUKU BARU");
        try {
            System.out.print("  ISBN         : "); String isbn    = scanner.nextLine().trim();
            System.out.print("  Judul        : "); String judul   = scanner.nextLine().trim();
            System.out.print("  Penulis      : "); String penulis = scanner.nextLine().trim();
            Kategori kat = pilihKategori();
            if (kat == null) return;
            System.out.print("  Harga (Rp)   : "); double harga = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("  Stok awal    : "); int stok      = Integer.parseInt(scanner.nextLine().trim());

            layanan.tambahBuku(new Buku(isbn, judul, penulis, kat, harga, stok));
            ConsoleHelper.sukses("Buku berhasil ditambahkan!");
        } catch (NumberFormatException e) {
            ConsoleHelper.error("Format angka tidak valid.");
        } catch (Exception e) {
            ConsoleHelper.error(e.getMessage());
        }
    }

    // ── 4. Perbarui Buku ─────────────────────────────────────────────────────

    private static void menuPerbaruiBuku() {
        ConsoleHelper.subHeader("PERBARUI DATA BUKU");
        System.out.print("  Masukkan ISBN buku yang akan diperbarui: ");
        String isbn = scanner.nextLine().trim();

        Optional<Buku> existing = layanan.cariBerdasarkanIsbn(isbn);
        if (existing.isEmpty()) {
            ConsoleHelper.error("Buku tidak ditemukan.");
            return;
        }

        Buku lama = existing.get();
        ConsoleHelper.info("Data saat ini → " + lama);

        try {
            System.out.print("  Judul baru [" + lama.getJudul() + "]: ");
            String judul = bacaInput(lama.getJudul());

            System.out.print("  Penulis baru [" + lama.getPenulis() + "]: ");
            String penulis = bacaInput(lama.getPenulis());

            System.out.print("  Kategori baru (Enter = sama): ");
            Kategori kat = pilihKategoriOpsional(lama.getKategori());

            System.out.print("  Harga baru [" + lama.getHarga() + "]: ");
            String hargaStr = scanner.nextLine().trim();
            double harga = hargaStr.isEmpty() ? lama.getHarga() : Double.parseDouble(hargaStr);

            System.out.print("  Stok baru [" + lama.getStok() + "]: ");
            String stokStr = scanner.nextLine().trim();
            int stok = stokStr.isEmpty() ? lama.getStok() : Integer.parseInt(stokStr);

            boolean ok = layanan.perbaruiBuku(new Buku(isbn, judul, penulis, kat, harga, stok));
            if (ok) ConsoleHelper.sukses("Data buku berhasil diperbarui!");
            else    ConsoleHelper.error("Gagal memperbarui buku.");
        } catch (NumberFormatException e) {
            ConsoleHelper.error("Format angka tidak valid.");
        } catch (Exception e) {
            ConsoleHelper.error(e.getMessage());
        }
    }

    // ── 5. Hapus Buku ────────────────────────────────────────────────────────

    private static void menuHapusBuku() {
        ConsoleHelper.subHeader("HAPUS BUKU");
        System.out.print("  Masukkan ISBN buku yang akan dihapus: ");
        String isbn = scanner.nextLine().trim();

        Optional<Buku> buku = layanan.cariBerdasarkanIsbn(isbn);
        if (buku.isEmpty()) {
            ConsoleHelper.error("Buku tidak ditemukan.");
            return;
        }

        ConsoleHelper.info("Akan menghapus: " + buku.get().getJudul());
        System.out.print("  Konfirmasi hapus? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            layanan.hapusBuku(isbn);
            ConsoleHelper.sukses("Buku berhasil dihapus.");
        } else {
            ConsoleHelper.info("Penghapusan dibatalkan.");
        }
    }

    // ── 6. Beli Buku ─────────────────────────────────────────────────────────

    private static void menuBeli() {
        ConsoleHelper.subHeader("PEMBELIAN BUKU");
        try {
            System.out.print("  ISBN buku yang ingin dibeli: ");
            String isbn = scanner.nextLine().trim();

            Optional<Buku> buku = layanan.cariBerdasarkanIsbn(isbn);
            if (buku.isEmpty()) {
                ConsoleHelper.error("Buku tidak ditemukan.");
                return;
            }
            ConsoleHelper.info("Buku: " + buku.get().getJudul() +
                               " | Harga: Rp" + String.format("%.0f", buku.get().getHarga()) +
                               " | Stok: " + buku.get().getStok());
            System.out.println();
            ConsoleHelper.info("Simulasi diskon: ≥3 buku=5%, ≥5 buku=10%, ≥10 buku=20%");
            System.out.print("  Jumlah yang dibeli: ");
            int jumlah = Integer.parseInt(scanner.nextLine().trim());

            HasilTransaksi hasil = layanan.prosesPembelian(isbn, jumlah);
            System.out.println();
            System.out.println(hasil);
            ConsoleHelper.sukses("Transaksi berhasil! Stok diperbarui.");
        } catch (NumberFormatException e) {
            ConsoleHelper.error("Jumlah harus berupa angka.");
        } catch (Exception e) {
            ConsoleHelper.error(e.getMessage());
        }
    }

    // ── 7. Laporan ───────────────────────────────────────────────────────────

    private static void menuLaporan() {
        ConsoleHelper.subHeader("LAPORAN INVENTARIS");

        double nilaiTotal = layanan.totalNilaiInventaris();
        List<Buku> habis  = layanan.bukuStokHabis();
        List<Buku> kritis = layanan.bukuStokKritis(5);

        ConsoleHelper.info(String.format("Total nilai inventaris : Rp%.2f", nilaiTotal));
        ConsoleHelper.info(String.format("Total jumlah buku      : %d judul", layanan.semuaBuku().size()));
        System.out.println();

        System.out.println(ConsoleHelper.RED + "  ⚠ Buku Stok Habis:" + ConsoleHelper.RESET);
        ConsoleHelper.cetakTabelBuku(habis);

        System.out.println();
        System.out.println(ConsoleHelper.YELLOW + "  ⚠ Buku Stok Kritis (≤5):" + ConsoleHelper.RESET);
        ConsoleHelper.cetakTabelBuku(kritis);
    }

    // ── Helper Input ─────────────────────────────────────────────────────────

    private static String bacaInput(String defaultVal) {
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? defaultVal : input;
    }

    private static Kategori pilihKategori() {
        System.out.println("  Pilih kategori:");
        Kategori[] values = Kategori.values();
        for (int i = 0; i < values.length; i++) {
            System.out.printf("    [%d] %s%n", i + 1, values[i]);
        }
        System.out.print("  Pilihan: ");
        try {
            int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (idx >= 0 && idx < values.length) return values[idx];
            ConsoleHelper.error("Pilihan kategori tidak valid.");
            return null;
        } catch (NumberFormatException e) {
            ConsoleHelper.error("Input tidak valid.");
            return null;
        }
    }

    private static Kategori pilihKategoriOpsional(Kategori defaultKat) {
        System.out.println("  Pilih kategori (Enter = " + defaultKat + "):");
        Kategori[] values = Kategori.values();
        for (int i = 0; i < values.length; i++) {
            System.out.printf("    [%d] %s%n", i + 1, values[i]);
        }
        System.out.print("  Pilihan: ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) return defaultKat;
        try {
            int idx = Integer.parseInt(input) - 1;
            return (idx >= 0 && idx < values.length) ? values[idx] : defaultKat;
        } catch (NumberFormatException e) {
            return defaultKat;
        }
    }
}