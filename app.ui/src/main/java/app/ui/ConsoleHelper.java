package app.ui;

import java.util.List;

import app.data.Buku;

/**
 * Utilitas untuk mencetak output yang rapi dan konsisten ke konsol.
 */
class ConsoleHelper {

    static final String RESET  = "\u001B[0m";
    static final String BOLD   = "\u001B[1m";
    static final String CYAN   = "\u001B[36m";
    static final String GREEN  = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String RED    = "\u001B[31m";
    static final String BLUE   = "\u001B[34m";

    private static final int LEBAR = 70;

    private ConsoleHelper() {}

    static void garisPemisah() {
        System.out.println("─".repeat(LEBAR));
    }

    static void garisGanda() {
        System.out.println("═".repeat(LEBAR));
    }

    static void header(String teks) {
        garisGanda();
        int padding = (LEBAR - teks.length()) / 2;
        System.out.println(" ".repeat(Math.max(0, padding)) + BOLD + CYAN + teks + RESET);
        garisGanda();
    }

    static void subHeader(String teks) {
        System.out.println();
        System.out.println(BOLD + YELLOW + "  ▶  " + teks + RESET);
        garisPemisah();
    }

    static void sukses(String pesan) {
        System.out.println(GREEN + "  ✔  " + pesan + RESET);
    }

    static void error(String pesan) {
        System.out.println(RED + "  ✘  " + pesan + RESET);
    }

    static void info(String pesan) {
        System.out.println(BLUE + "  ℹ  " + pesan + RESET);
    }

    static void cetakTabelBuku(List<Buku> daftar) {
        if (daftar.isEmpty()) {
            info("Tidak ada buku untuk ditampilkan.");
            return;
        }
        System.out.printf("  %-14s %-30s %-20s %-12s %8s %5s%n",
                "ISBN", "Judul", "Penulis", "Kategori", "Harga", "Stok");
        garisPemisah();
        for (Buku b : daftar) {
            String stokStr = b.getStok() == 0
                    ? RED + String.format("%5d", b.getStok()) + RESET
                    : b.getStok() <= 5
                        ? YELLOW + String.format("%5d", b.getStok()) + RESET
                        : String.format("%5d", b.getStok());

            System.out.printf("  %-14s %-30s %-20s %-12s %8.0f %s%n",
                    b.getIsbn(),
                    truncate(b.getJudul(), 30),
                    truncate(b.getPenulis(), 20),
                    truncate(b.getKategori().toString(), 12),
                    b.getHarga(),
                    stokStr);
        }
        garisPemisah();
        System.out.printf("  Total: %d buku%n", daftar.size());
    }

    private static String truncate(String s, int max) {
        return s.length() <= max ? s : s.substring(0, max - 1) + "…";
    }
}