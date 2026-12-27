public class Buku {
    int id;
    String judul;
    String penulis;
    String kategori;
    int tahun;
    int halaman;

    public Buku(int id, String judul, String penulis, String kategori, int tahun, int halaman) {
        this.id = id;
        this.judul = judul;
        this.penulis = penulis;
        this.kategori = kategori;
        this.tahun = tahun;
        this.halaman = halaman;
    }

    @Override
    public String toString() {
        return Format.formatBuku(this);
    }
}
