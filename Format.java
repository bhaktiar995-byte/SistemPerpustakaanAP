import java.util.List;
import java.util.Map;

public class Format {
    private static final String GARIS_PANJANG =
            "------------------------------------------------------------------------------------------------";
    private static final String GARIS_MENU =
            "==============================================";

    public static String formatBuku(Buku buku) {
        return String.format("[%d] %-26s | %-22s | %-17s | %d | %3d hal",
                buku.id, buku.judul, buku.penulis, buku.kategori, buku.tahun, buku.halaman);
    }

    public static void tampilkanHeaderMenu() {
        System.out.println("\n" + GARIS_MENU);
        System.out.println("     SISTEM PERPUSTAKAAN - PROJECT ALPRO      ");
        System.out.println(GARIS_MENU);
        System.out.println("1. Tampilkan Semua Data Buku (20 Data)");
        System.out.println("2. Sorting Buku (Merge Sort - Tahun Terbit)");
        System.out.println("3. Sorting Buku (Insertion Sort - ID Buku)");
        System.out.println("4. Searching Buku (Linear Search - Judul)");
        System.out.println("5. Searching Buku (Binary Search - ID Buku)");
        System.out.println("6. Binary Search Tree (Inorder / Search / Pred / Succ)");
        System.out.println("7. Greedy Algorithm (Pilih Maks. Buku per Target Halaman)");
        System.out.println("8. Huffman Coding (Kompresi Judul Buku)");
        System.out.println("0. Keluar");
        System.out.print("Pilih menu: ");
    }

    public static void tampilkanSubHeader(String judul) {
        System.out.println("\n--- " + judul + " ---");
    }

    public static void tampilkanList(List<Buku> list) {
        System.out.println(GARIS_PANJANG);
        for (Buku b : list) {
            System.out.println(b);
        }
        System.out.println(GARIS_PANJANG);
    }

    public static void tampilkanHasilGreedy(List<Buku> terpilih, int totalHalaman, int batasHalaman) {
        tampilkanSubHeader("Hasil Greedy (Batas " + batasHalaman + " halaman)");
        if (terpilih.isEmpty()) {
            System.out.println("Batas halaman terlalu kecil untuk memilih buku.");
            return;
        }
        tampilkanList(terpilih);
        System.out.println("Total buku terpilih : " + terpilih.size() + " buku");
        System.out.println("Total halaman       : " + totalHalaman + " / " + batasHalaman + " halaman");
    }

    public static void tampilkanHasilHuffman(
            Map<Character, String> codeMap,
            Map<Character, Integer> freqMap,
            String text,
            String encoded) {
        tampilkanSubHeader("Tabel Frekuensi & Kode Huffman");
        for (Map.Entry<Character, String> entry : codeMap.entrySet()) {
            String tampilChar = (entry.getKey() == ' ') ? "[SPASI]" : String.valueOf(entry.getKey());
            System.out.printf("Karakter: %-8s | Frekuensi: %2d | Kode: %s%n",
                    tampilChar, freqMap.get(entry.getKey()), entry.getValue());
        }

        int bitAwal = text.length() * 8;
        int bitAkhir = encoded.length();
        System.out.println("\nTeks Asli     : " + text);
        System.out.println("Hasil Encoding: " + encoded);
        System.out.println("Ukuran Awal   : " + bitAwal + " bit (ASCII 8-bit)");
        System.out.println("Ukuran Huffman: " + bitAkhir + " bit");
    }
}
