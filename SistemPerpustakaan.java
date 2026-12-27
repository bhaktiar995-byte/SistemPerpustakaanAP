import java.util.*;

// ===================== CLASS DATA BUKU =====================
class Buku {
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
        return String.format("[%d] %-26s | %-22s | %-17s | %d | %3d hal",
                id, judul, penulis, kategori, tahun, halaman);
    }
}

// ===================== BINARY SEARCH TREE (BST) =====================
class BSTNode {
    Buku data;
    BSTNode left, right;

    public BSTNode(Buku data) {
        this.data = data;
    }
}

class BSTPerpustakaan {
    BSTNode root;

    public void insert(Buku data) {
        root = insertRec(root, data);
    }

    private BSTNode insertRec(BSTNode root, Buku data) {
        if (root == null) return new BSTNode(data);
        if (data.id < root.data.id) {
            root.left = insertRec(root.left, data);
        } else if (data.id > root.data.id) {
            root.right = insertRec(root.right, data);
        }
        return root;
    }

    // 1. Search pada BST
    public Buku search(int id) {
        BSTNode curr = root;
        while (curr != null) {
            if (id == curr.data.id) return curr.data;
            curr = (id < curr.data.id) ? curr.left : curr.right;
        }
        return null;
    }

    // 2. Inorder Traversal pada BST
    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(BSTNode node) {
        if (node != null) {
            inorderRec(node.left);
            System.out.println(node.data);
            inorderRec(node.right);
        }
    }

    // 3. Predecessor (node dengan ID terbesar yang lebih kecil dari target)
    public Buku findPredecessor(int id) {
        BSTNode curr = root;
        BSTNode pred = null;
        while (curr != null) {
            if (id > curr.data.id) {
                pred = curr;
                curr = curr.right;
            } else {
                curr = curr.left;
            }
        }
        return (pred != null) ? pred.data : null;
    }

    // 4. Successor (node dengan ID terkecil yang lebih besar dari target)
    public Buku findSuccessor(int id) {
        BSTNode curr = root;
        BSTNode succ = null;
        while (curr != null) {
            if (id < curr.data.id) {
                succ = curr;
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        return (succ != null) ? succ.data : null;
    }
}

// ===================== HUFFMAN CODING =====================
class HuffmanNode implements Comparable<HuffmanNode> {
    char ch;
    int freq;
    HuffmanNode left, right;

    HuffmanNode(char ch, int freq) {
        this.ch = ch;
        this.freq = freq;
    }

    HuffmanNode(int freq, HuffmanNode left, HuffmanNode right) {
        this.ch = '\0';
        this.freq = freq;
        this.left = left;
        this.right = right;
    }

    @Override
    public int compareTo(HuffmanNode other) {
        return this.freq - other.freq;
    }
}

class HuffmanCoding {
    private Map<Character, String> codeMap = new HashMap<>();

    public void buildAndEncode(String text) {
        if (text == null || text.isEmpty()) {
            System.out.println("Teks kosong!");
            return;
        }
        codeMap.clear();

        // Hitung frekuensi karakter
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : text.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        // Bangun Min-Heap / PriorityQueue untuk Pohon Huffman
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            pq.add(new HuffmanNode(entry.getKey(), entry.getValue()));
        }

        if (pq.size() == 1) {
            HuffmanNode only = pq.poll();
            codeMap.put(only.ch, "0");
        } else {
            while (pq.size() > 1) {
                HuffmanNode left = pq.poll();
                HuffmanNode right = pq.poll();
                HuffmanNode parent = new HuffmanNode(left.freq + right.freq, left, right);
                pq.add(parent);
            }
            generateCodes(pq.peek(), "");
        }

        // Tampilkan tabel kode Huffman
        System.out.println("\n--- Tabel Frekuensi & Kode Huffman ---");
        for (Map.Entry<Character, String> entry : codeMap.entrySet()) {
            String tampilChar = (entry.getKey() == ' ') ? "[SPASI]" : String.valueOf(entry.getKey());
            System.out.printf("Karakter: %-8s | Frekuensi: %2d | Kode: %s%n",
                    tampilChar, freqMap.get(entry.getKey()), entry.getValue());
        }

        // Encoding teks
        StringBuilder encoded = new StringBuilder();
        for (char c : text.toCharArray()) {
            encoded.append(codeMap.get(c));
        }

        int bitAwal = text.length() * 8;
        int bitAkhir = encoded.length();
        System.out.println("\nTeks Asli     : " + text);
        System.out.println("Hasil Encoding: " + encoded);
        System.out.println("Ukuran Awal   : " + bitAwal + " bit (ASCII 8-bit)");
        System.out.println("Ukuran Huffman: " + bitAkhir + " bit");
    }

    private void generateCodes(HuffmanNode node, String code) {
        if (node == null) return;
        if (node.left == null && node.right == null) {
            codeMap.put(node.ch, code);
            return;
        }
        generateCodes(node.left, code + "0");
        generateCodes(node.right, code + "1");
    }
}

// ===================== MAIN PROGRAM =====================
public class SistemPerpustakaan {
    static List<Buku> daftarBuku = new ArrayList<>();
    static BSTPerpustakaan bst = new BSTPerpustakaan();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        initData();

        int pilihan;
        do {
            System.out.println("\n==============================================");
            System.out.println("     SISTEM PERPUSTAKAAN - PROJECT ALPRO      ");
            System.out.println("==============================================");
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
            pilihan = bacaInt();

            switch (pilihan) {
                case 1 -> tampilkanList(daftarBuku);
                case 2 -> {
                    List<Buku> copy = new ArrayList<>(daftarBuku);
                    mergeSortByTahun(copy, 0, copy.size() - 1);
                    System.out.println("\n--- Hasil Merge Sort (Tahun Terbit Ascending) ---");
                    tampilkanList(copy);
                }
                case 3 -> {
                    List<Buku> copy = new ArrayList<>(daftarBuku);
                    insertionSortById(copy);
                    System.out.println("\n--- Hasil Insertion Sort (ID Buku Ascending) ---");
                    tampilkanList(copy);
                }
                case 4 -> {
                    System.out.print("Masukkan kata kunci judul buku: ");
                    String keyword = sc.nextLine();
                    linearSearchByJudul(daftarBuku, keyword);
                }
                case 5 -> {
                    System.out.print("Masukkan ID Buku yang dicari: ");
                    int targetId = bacaInt();
                    List<Buku> sorted = new ArrayList<>(daftarBuku);
                    insertionSortById(sorted); // Urutkan manual dulu sebelum Binary Search
                    int idx = binarySearchById(sorted, targetId);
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
                    greedyPilihBuku(daftarBuku, batasHalaman);
                }
                case 8 -> {
                    System.out.print("Masukkan ID Buku untuk di-encode judulnya (contoh: 105): ");
                    int idHuff = bacaInt();
                    Buku b = bst.search(idHuff);
                    if (b != null) {
                        new HuffmanCoding().buildAndEncode(b.judul);
                    } else {
                        System.out.println("ID tidak ditemukan. Menggunakan teks input manual:");
                        System.out.print("Masukkan teks: ");
                        new HuffmanCoding().buildAndEncode(sc.nextLine());
                    }
                }
                case 0 -> System.out.println("Terima kasih telah menggunakan Sistem Perpustakaan!");
                default -> System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);
    }

    // Inisialisasi 20 Data Dummy
    static void initData() {
        Buku[] dataAwal = {
            new Buku(105, "Algoritma dan Pemrograman", "Rinaldi Munir", "Informatika", 2021, 320),
            new Buku(112, "Struktur Data Java", "Abdul Kadir", "Informatika", 2020, 280),
            new Buku(101, "Laskar Pelangi", "Andrea Hirata", "Fiksi", 2005, 529),
            new Buku(118, "Bumi Manusia", "Pramoedya Ananta Toer", "Fiksi", 1980, 535),
            new Buku(108, "Atomic Habits", "James Clear", "Pengembangan Diri", 2018, 352),
            new Buku(120, "Clean Code", "Robert C. Martin", "Informatika", 2008, 464),
            new Buku(103, "Filosofi Teras", "Henry Manampiring", "Pengembangan Diri", 2018, 320),
            new Buku(115, "Jaringan Komputer", "Onno W. Purbo", "Informatika", 2019, 250),
            new Buku(107, "Basis Data Relasional", "Fathansyah", "Informatika", 2017, 410),
            new Buku(114, "Negeri 5 Menara", "Ahmad Fuadi", "Fiksi", 2009, 423),
            new Buku(102, "Deep Learning Dasar", "Ian Goodfellow", "Informatika", 2016, 775),
            new Buku(119, "Psikologi Uang", "Morgan Housel", "Keuangan", 2020, 252),
            new Buku(109, "Sang Pemimpi", "Andrea Hirata", "Fiksi", 2006, 292),
            new Buku(111, "Matematika Diskrit", "Rinaldi Munir", "Informatika", 2020, 540),
            new Buku(104, "Sapiens", "Yuval Noah Harari", "Sejarah", 2011, 512),
            new Buku(116, "Pulang", "Tere Liye", "Fiksi", 2015, 400),
            new Buku(106, "Metode Numerik", "Rinaldi Munir", "Informatika", 2015, 380),
            new Buku(113, "Sistem Operasi", "Abraham Silberschatz", "Informatika", 2018, 600),
            new Buku(110, "Laut Bercerita", "Leila S. Chudori", "Fiksi", 2017, 379),
            new Buku(117, "Start With Why", "Simon Sinek", "Pengembangan Diri", 2009, 256)
        };

        for (Buku b : dataAwal) {
            daftarBuku.add(b);
            bst.insert(b);
        }
    }

    // ---------- 1. SORTING MANUAL: MERGE SORT (BY TAHUN) ----------
    static void mergeSortByTahun(List<Buku> list, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSortByTahun(list, left, mid);
            mergeSortByTahun(list, mid + 1, right);
            merge(list, left, mid, right);
        }
    }

    static void merge(List<Buku> list, int left, int mid, int right) {
        List<Buku> temp = new ArrayList<>();
        int i = left, j = mid + 1;

        while (i <= mid && j <= right) {
            if (list.get(i).tahun <= list.get(j).tahun) {
                temp.add(list.get(i++));
            } else {
                temp.add(list.get(j++));
            }
        }
        while (i <= mid) temp.add(list.get(i++));
        while (j <= right) temp.add(list.get(j++));

        for (int k = 0; k < temp.size(); k++) {
            list.set(left + k, temp.get(k));
        }
    }

    // ---------- 2. SORTING MANUAL: INSERTION SORT (BY ID) ----------
    static void insertionSortById(List<Buku> list) {
        for (int i = 1; i < list.size(); i++) {
            Buku key = list.get(i);
            int j = i - 1;
            while (j >= 0 && list.get(j).id > key.id) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    // ---------- 3. SEARCHING 1: LINEAR SEARCH (BY JUDUL) ----------
    static void linearSearchByJudul(List<Buku> list, String keyword) {
        boolean found = false;
        System.out.println("\n--- Hasil Linear Search: \"" + keyword + "\" ---");
        for (Buku b : list) {
            if (b.judul.toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Tidak ada buku yang cocok.");
        }
    }

    // ---------- 4. SEARCHING 2: BINARY SEARCH (BY ID) ----------
    static int binarySearchById(List<Buku> sortedList, int targetId) {
        int low = 0, high = sortedList.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int midId = sortedList.get(mid).id;
            if (midId == targetId) return mid;
            else if (midId < targetId) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    // ---------- 5. SUB-MENU BST ----------
    static void menuBST() {
        System.out.println("\n--- Menu Binary Search Tree (BST) ---");
        System.out.println("1. Inorder Traversal (Urut berdasarkan ID)");
        System.out.println("2. Search BST (by ID)");
        System.out.println("3. Cari Predecessor (by ID)");
        System.out.println("4. Cari Successor (by ID)");
        System.out.print("Pilih: ");
        int sub = bacaInt();

        switch (sub) {
            case 1 -> {
                System.out.println("\n--- Hasil BST Inorder ---");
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

    // ---------- 6. GREEDY ALGORITHM ----------
    // Strategi Greedy: Pilih buku dengan jumlah halaman paling sedikit dulu
    // agar jumlah buku yang terbaca maksimal dalam batas halaman tertentu.
    static void greedyPilihBuku(List<Buku> list, int batasHalaman) {
        List<Buku> urut = new ArrayList<>(list);
        // Insertion sort manual berdasarkan halaman ascending
        for (int i = 1; i < urut.size(); i++) {
            Buku key = urut.get(i);
            int j = i - 1;
            while (j >= 0 && urut.get(j).halaman > key.halaman) {
                urut.set(j + 1, urut.get(j));
                j--;
            }
            urut.set(j + 1, key);
        }

        List<Buku> terpilih = new ArrayList<>();
        int totalHalaman = 0;

        for (Buku b : urut) {
            if (totalHalaman + b.halaman <= batasHalaman) {
                terpilih.add(b);
                totalHalaman += b.halaman;
            }
        }

        System.out.println("\n--- Hasil Greedy (Batas " + batasHalaman + " halaman) ---");
        if (terpilih.isEmpty()) {
            System.out.println("Batas halaman terlalu kecil untuk memilih buku.");
        } else {
            tampilkanList(terpilih);
            System.out.println("Total buku terpilih : " + terpilih.size() + " buku");
            System.out.println("Total halaman       : " + totalHalaman + " / " + batasHalaman + " halaman");
        }
    }

    // Utility
    static void tampilkanList(List<Buku> list) {
        System.out.println("------------------------------------------------------------------------------------------------");
        for (Buku b : list) {
            System.out.println(b);
        }
        System.out.println("------------------------------------------------------------------------------------------------");
    }

    static int bacaInt() {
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