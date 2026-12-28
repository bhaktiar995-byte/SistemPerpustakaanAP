# Sistem Perpustakaan AP

Aplikasi konsol Java untuk menampilkan, mengurutkan, dan mencari data buku.
Aplikasi juga mendemonstrasikan Binary Search Tree, pemilihan buku dengan
algoritma greedy, dan kompresi teks menggunakan Huffman coding.

## Menjalankan aplikasi

Siapkan JDK 17 atau lebih baru. Dari folder utama repositori, jalankan perintah
berikut di terminal macOS, Linux, atau Git Bash.

```sh
javac --release 17 -encoding UTF-8 -d out $(find src/main/java -name '*.java')
java -cp out perpustakaan.App
```

## Struktur kode

Di bawah `src/main/java/perpustakaan/`:

| Lokasi | Isi |
| --- | --- |
| `App.java` | Titik masuk aplikasi dan alur menu konsol |
| `model/` | Model buku |
| `data/` | Data awal katalog buku |
| `algoritma/` | Pengurutan, pencarian, BST, greedy, dan Huffman |
| `tampilan/` | Format menu dan hasil di konsol |
