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
        if (data.getId() < node.data.getId()) {
            node.left = insertRec(node.left, data);
        } else if (data.getId() > node.data.getId()) {
            node.right = insertRec(node.right, data);
        }
        return node;
    }

    // 1. Search pada BST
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

    // 2. Inorder Traversal pada BST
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
                succ = curr;
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        return (succ != null) ? succ.data : null;
    }
}
