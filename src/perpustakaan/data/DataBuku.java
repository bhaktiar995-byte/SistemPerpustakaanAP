package perpustakaan.data;

import perpustakaan.model.Buku;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DataBuku {
    public static List<Buku> getDaftarBuku() {
        return new ArrayList<>(Arrays.asList(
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
        ));
    }
}
