# Sistem Perpustakaan AP

**Proyek Algoritma dan Pemrograman · Aplikasi konsol Java**

Jelajahi katalog berisi 20 buku dan lihat bagaimana algoritma pengurutan,
pencarian, Binary Search Tree, greedy, dan Huffman bekerja pada data yang sama.
Katalog dimuat dari kode Java saat aplikasi dibuka, sehingga kamu bisa langsung
mencoba semua menu tanpa menyiapkan database atau memasang library tambahan.

## Menjalankan aplikasi

Siapkan **JDK 17 atau lebih baru**. Jika belum memiliki salinan proyek, jalankan:

```sh
git clone https://github.com/bhaktiar995-byte/SistemPerpustakaanAP.git
cd SistemPerpustakaanAP
```

Dari folder utama proyek, kompilasi lalu jalankan aplikasi.

**macOS, Linux, atau Git Bash**

```sh
javac --release 17 -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out perpustakaan.App
```

**Windows PowerShell**

```powershell
$sumber = Get-ChildItem -Path src -Recurse -Filter *.java -File |
    Select-Object -ExpandProperty FullName
javac --release 17 -encoding UTF-8 -d out $sumber
java -cp out perpustakaan.App
```

Ketik nomor menu lalu tekan **Enter**. Pilih `0` untuk keluar.

## Tampilan menu utama

![Tampilan menu utama Sistem Perpustakaan AP dengan pilihan 1–8 dan 0 untuk keluar](docs/images/menu-utama.png)

## Panduan menu

| Menu | Fitur | Cara menggunakan |
| :---: | --- | --- |
| `1` | Tampilkan katalog | Lihat ID, judul, penulis, kategori, tahun terbit, dan jumlah halaman semua buku. |
| `2` | Merge Sort | Urutkan katalog dari tahun terbit paling lama ke paling baru. |
| `3` | Insertion Sort | Urutkan katalog dari ID terkecil ke terbesar. |
| `4` | Linear Search | Masukkan sebagian judul. Pencarian mengabaikan perbedaan huruf besar dan kecil. |
| `5` | Binary Search | Masukkan ID buku. Aplikasi mengurutkan ID sebelum melakukan pencarian. |
| `6` | Binary Search Tree | Di submenu, pilih `1` untuk melihat urutan ID, `2` untuk mencari buku, `3` untuk mencari ID terdekat di bawah ID acuan, atau `4` untuk mencari ID terdekat di atasnya. |
| `7` | Greedy | Masukkan batas halaman. Aplikasi memilih sebanyak mungkin buku dengan mendahulukan buku yang halamannya paling sedikit. |
| `8` | Huffman Coding | Masukkan ID buku untuk mengodekan judulnya. Jika ID tidak ditemukan, aplikasi meminta teks manual. |
| `0` | Keluar | Tutup aplikasi. |

## Contoh hasil dari konsol

**Cari judul** dengan memilih menu `4` dan memasukkan kata kunci `laskar`.

```text
--- Hasil Linear Search: "laskar" ---
[101] Laskar Pelangi             | Andrea Hirata          | Fiksi             | 2005 | 529 hal
```

**Pilih bacaan** dengan memilih menu `7` dan memasukkan batas `800` halaman.

```text
Total buku terpilih : 3 buku
Total halaman       : 758 / 800 halaman
```

**Coba Huffman** dengan memilih menu `8`, memasukkan ID `105`, lalu melihat ringkasan ukuran judul *Algoritma dan Pemrograman*.

```text
Ukuran Awal   : 200 bit (ASCII 8-bit)
Ukuran Huffman: 92 bit
```

Angka 92 bit adalah panjang kode untuk teks tersebut. Ukuran tabel kode Huffman tidak ikut dihitung.

## Struktur proyek

Semua kode Java ada di `src/perpustakaan/`.

| Lokasi | Isi |
| --- | --- |
| [`App.java`](src/perpustakaan/App.java) | Titik masuk aplikasi, pembacaan input, dan alur menu. |
| [`model/`](src/perpustakaan/model) | Model `Buku` dan atributnya. |
| [`data/`](src/perpustakaan/data) | Data awal katalog di `DataBuku.java`. |
| [`algoritma/`](src/perpustakaan/algoritma) | Implementasi pengurutan, pencarian, BST, greedy, dan Huffman. |
| [`tampilan/`](src/perpustakaan/tampilan) | Format menu dan hasil yang ditampilkan di konsol. |

## Identitas kelompok

| Keterangan | Isi |
| --- | --- |
| Nama/nomor kelompok | [Kelompok 7 / Sistem Perpustakaan] |
| Kelas | [D] |
| Mata kuliah | Algoritma dan Pemrograman |
| Dosen pengampu | [Navira Rahma Salsabila, S.Kom., M.Kom.] |

| No. | Nama lengkap | NIM |
| :---: | --- | --- |
| 1 | [Habib Riziq Alfaruq] | [202510370110117] |
| 2 | [Aditya Yusuf Bakhtiar] | [202510370110120] |
| 3 | [David Agil Firmansyah] | [202510370110122] |
| 4 | [Muhammad Muslim Noor Asufie] | [202510370110124] |
