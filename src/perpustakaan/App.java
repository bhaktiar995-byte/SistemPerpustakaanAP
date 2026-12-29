 package perpustakaan;

import perpustakaan.algoritma.BST;
import perpustakaan.algoritma.Greedy;
import perpustakaan.algoritma.Huffman;
import perpustakaan.algoritma.Search;
import perpustakaan.algoritma.Sortir;
import perpustakaan.data.DataBuku;
import perpustakaan.model.Buku;
import perpustakaan.tampilan.Format;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    private static final List<Buku> daftarBuku = DataBuku.getDaftarBuku();
    private static final BST bst = new BST();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        bst.insertAll(daftarBuku);

        int pilihan;
        do {
            Format.tampilkanHeaderMenu();
            pilihan = bacaInt();

            switch (pilihan) {
                case 1 -> Format.tampilkanList(daftarBuku);
                case 2 -> {
                    List<Buku> copy = new ArrayList<>(daftarBuku);
                    Sortir.mergeSortByTahun(copy);
                    Format.tampilkanSubHeader("Hasil Merge Sort (Tahun Terbit Ascending)");
                    Format.tampilkanList(copy);
                }
                case 3 -> {
                    List<Buku> copy = new ArrayList<>(daftarBuku);
                    Sortir.insertionSortById(copy);
                    Format.tampilkanSubHeader("Hasil Insertion Sort (ID Buku Ascending)");
                    Format.tampilkanList(copy);
                }
                case 4 -> {
                    System.out.print("Masukkan kata kunci judul buku: ");
                    String keyword = sc.nextLine();
                    Format.tampilkanSubHeader("Hasil Linear Search: \"" + keyword + "\"");
                    List<Buku> hasil = Search.linearSearchByJudul(daftarBuku, keyword);
                    if (hasil.isEmpty()) {
                        System.out.println("Tidak ada buku yang cocok.");
                    } else {
                        for (Buku b : hasil) {
                            System.out.println(b);
                        }
                    }
                }
                case 5 -> {
                    System.out.print("Masukkan ID Buku yang dicari: ");
                    int targetId = bacaInt();
                    List<Buku> sorted = new ArrayList<>(daftarBuku);
                    Sortir.insertionSortById(sorted);
                    int idx = Search.binarySearchById(sorted, targetId);
                    if (idx != -1) {
                        System.out.println("Buku ditemukan: " + sorted.get(idx));
                    } else {
                        System.out.println("Buku dengan ID " + targetId + " tidak ditemukan.");
                    }
                }
                case 6 -> menuBST();
                case 7 -> {
                    System.out.print("Masukkan batas maksimal total halaman yang ingin dibaca: ");
                    int batasHalaman = bacaInt();
                    Greedy.pilihBuku(daftarBuku, batasHalaman);
                }
                case 8 -> {
                    System.out.print("Masukkan ID Buku untuk di-encode judulnya (contoh: 105): ");
                    int idHuff = bacaInt();
                    Buku b = bst.search(idHuff);
                    if (b != null) {
                        new Huffman().buildAndEncode(b.getJudul());
                    } else {
                        System.out.println("ID tidak ditemukan. Menggunakan teks input manual:");
                        System.out.print("Masukkan teks: ");
                        new Huffman().buildAndEncode(sc.nextLine());
                    }
                }
                case 0 -> System.out.println("Terima kasih telah menggunakan Sistem Perpustakaan!");
                default -> System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        sc.close();
    }

    private static void menuBST() {
        Format.tampilkanSubHeader("Menu Binary Search Tree (BST)");
        System.out.println("1. Inorder Traversal (Urut berdasarkan ID)");
        System.out.println("2. Search BST (by ID)");
        System.out.println("3. Cari Predecessor (by ID)");
        System.out.println("4. Cari Successor (by ID)");
        System.out.print("Pilih: ");
        int sub = bacaInt();

        switch (sub) {
            case 1 -> {
                Format.tampilkanSubHeader("Hasil BST Inorder");
                bst.inorder();
            }
            case 2 -> {
                System.out.print("Masukkan ID Buku: ");
                Buku b = bst.search(bacaInt());
                System.out.println(b != null ? "Ditemukan: " + b : "Tidak ditemukan di BST.");
            }
            case 3 -> {
                System.out.print("Masukkan ID Buku acuan: ");
                Buku pred = bst.findPredecessor(bacaInt());
                System.out.println(pred != null ? "Predecessor: " + pred : "Tidak memiliki Predecessor.");
            }
            case 4 -> {
                System.out.print("Masukkan ID Buku acuan: ");
                Buku succ = bst.findSuccessor(bacaInt());
                System.out.println(succ != null ? "Successor: " + succ : "Tidak memiliki Successor.");
            }
            default -> System.out.println("Pilihan tidak valid.");
        }
    }

    private static int bacaInt() {
        while (true) {
            try {
                String line = sc.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Input harus angka, coba lagi: ");
            }
        }
    }
}
