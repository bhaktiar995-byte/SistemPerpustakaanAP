package perpustakaan.algoritma;

import perpustakaan.tampilan.Format;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Huffman {
    private static class Node implements Comparable<Node> {
        char ch;
        int freq;
        Node left;
        Node right;

        Node(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
        }

        Node(int freq, Node left, Node right) {
            this.ch = '\0';
            this.freq = freq;
            this.left = left;
            this.right = right;
        }

        @Override
        public int compareTo(Node other) {
            return this.freq - other.freq;
        }
    }

    private final Map<Character, String> codeMap = new HashMap<>();

    public void buildAndEncode(String text) {
        if (text == null || text.isEmpty()) {
            System.out.println("Teks kosong!");
            return;
        }
        codeMap.clear();

        // Hitung jumlah kemunculan setiap karakter untuk menjadi bobot daun.
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : text.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        // Antrean prioritas menempatkan simpul dengan frekuensi terkecil di depan.
        PriorityQueue<Node> pq = new PriorityQueue<>();
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            pq.add(new Node(entry.getKey(), entry.getValue()));
        }

        // Jika hanya ada satu jenis karakter, beri kode 0 agar hasil berisi bit.
        if (pq.size() == 1) {
            Node only = pq.poll();
            codeMap.put(only.ch, "0");
        } else {
            // Gabungkan dua simpul teringan sampai tersisa satu akar.
            while (pq.size() > 1) {
                Node left = pq.poll();
                Node right = pq.poll();
                Node parent = new Node(left.freq + right.freq, left, right);
                pq.add(parent);
            }
            generateCodes(pq.peek(), "");
        }

        // Ganti tiap karakter dengan kode bit dari tabel yang sudah dibentuk.
        StringBuilder encoded = new StringBuilder();
        for (char c : text.toCharArray()) {
            encoded.append(codeMap.get(c));
        }

        Format.tampilkanHasilHuffman(codeMap, freqMap, text, encoded.toString());
    }

    private void generateCodes(Node node, String code) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            codeMap.put(node.ch, code);
            return;
        }
        // Jalur kiri menambah 0 dan jalur kanan menambah 1 pada kode.
        generateCodes(node.left, code + "0");
        generateCodes(node.right, code + "1");
    }
}
