package perpustakaan.algoritma;

import perpustakaan.model.Buku;

import java.util.List;

public class BST {
    private static class Node {
        Buku data;
        Node left;
        Node right;

        Node(Buku data) {
            this.data = data;
        }
    }

    private Node root;

    public void insertAll(List<Buku> daftarBuku) {
        for (Buku b : daftarBuku) {
            insert(b);
        }
    }

    public void insert(Buku data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node node, Buku data) {
        if (node == null) {
            return new Node(data);
        }
        // ID lebih kecil masuk ke kiri, ID lebih besar ke kanan. ID sama diabaikan.
        if (data.getId() < node.data.getId()) {
            node.left = insertRec(node.left, data);
        } else if (data.getId() > node.data.getId()) {
            node.right = insertRec(node.right, data);
        }
        return node;
    }

    // Mulai dari akar dan pilih cabang berdasarkan perbandingan ID.
    public Buku search(int id) {
        Node curr = root;
        while (curr != null) {
            if (id == curr.data.getId()) {
                return curr.data;
            }
            curr = (id < curr.data.getId()) ? curr.left : curr.right;
        }
        return null;
    }

    // Kunjungi kiri, node saat ini, lalu kanan untuk mencetak ID secara menaik.
    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(Node node) {
        if (node != null) {
            inorderRec(node.left);
            System.out.println(node.data);
            inorderRec(node.right);
        }
    }

    // 3. Predecessor (node dengan ID terbesar yang lebih kecil dari target)
    public Buku findPredecessor(int id) {
        Node curr = root;
        Node pred = null;
        while (curr != null) {
            if (id > curr.data.getId()) {
                // Simpan kandidat yang lebih kecil, lalu cari kandidat lebih besar di kanan.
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
        Node curr = root;
        Node succ = null;
        while (curr != null) {
            if (id < curr.data.getId()) {
                // Simpan kandidat yang lebih besar, lalu cari kandidat lebih kecil di kiri.
                succ = curr;
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        return (succ != null) ? succ.data : null;
    }
}
