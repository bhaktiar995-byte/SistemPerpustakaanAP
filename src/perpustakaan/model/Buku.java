package perpustakaan.model;

public class Buku {
    private final int id;
    private final String judul;
    private final String penulis;
    private final String kategori;
    private final int tahun;
    private final int halaman;

    public Buku(int id, String judul, String penulis, String kategori, int tahun, int halaman) {
        this.id = id;
        this.judul = judul;
        this.penulis = penulis;
        this.kategori = kategori;
        this.tahun = tahun;
        this.halaman = halaman;
    }

    public int getId() {
        return id;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public String getKategori() {
        return kategori;
    }

    public int getTahun() {
        return tahun;
    }

    public int getHalaman() {
        return halaman;
    }

    @Override
    public String toString() {
        return String.format("[%d] %-26s | %-22s | %-17s | %d | %3d hal",
                id, judul, penulis, kategori, tahun, halaman);
    }
}
