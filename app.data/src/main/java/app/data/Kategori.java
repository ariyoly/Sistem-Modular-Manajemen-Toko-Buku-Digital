package app.data;

/**
 * Enum yang merepresentasikan kategori buku yang tersedia.
 */
public enum Kategori {
    FIKSI("Fiksi"),
    NON_FIKSI("Non-Fiksi"),
    SAINS("Sains & Teknologi"),
    SEJARAH("Sejarah"),
    BISNIS("Bisnis & Ekonomi"),
    PENDIDIKAN("Pendidikan"),
    SENI("Seni & Budaya"),
    LAINNYA("Lainnya");

    private final String label;

    Kategori(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}