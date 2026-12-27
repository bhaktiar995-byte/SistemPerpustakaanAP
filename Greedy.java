import java.util.ArrayList;
import java.util.List;

public class Greedy {

    public static void pilihBuku(List<Buku> list, int batasHalaman) {
        List<Buku> urut = new ArrayList<>(list);
        Sortir.insertionSortByHalaman(urut);

        List<Buku> terpilih = new ArrayList<>();
        int totalHalaman = 0;

        for (Buku b : urut) {
            if (totalHalaman + b.halaman <= batasHalaman) {
                terpilih.add(b);
                totalHalaman += b.halaman;
            }
        }

        Format.tampilkanHasilGreedy(terpilih, totalHalaman, batasHalaman);
    }
}
