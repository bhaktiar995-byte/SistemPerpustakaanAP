package perpustakaan.algoritma;

import perpustakaan.model.Buku;
import perpustakaan.tampilan.Format;

import java.util.ArrayList;
import java.util.List;

public class Greedy {

    public static void pilihBuku(List<Buku> list, int batasHalaman) {
        // Urutkan salinan dari yang paling sedikit halamannya agar katalog tetap utuh.
        List<Buku> urut = new ArrayList<>(list);
        Sortir.insertionSortByHalaman(urut);

        List<Buku> terpilih = new ArrayList<>();
        int totalHalaman = 0;

        // Tambahkan buku hanya jika jumlah halaman gabungannya masih muat.
        for (Buku b : urut) {
            if (totalHalaman + b.getHalaman() <= batasHalaman) {
                terpilih.add(b);
                totalHalaman += b.getHalaman();
            }
        }

        Format.tampilkanHasilGreedy(terpilih, totalHalaman, batasHalaman);
    }
}
