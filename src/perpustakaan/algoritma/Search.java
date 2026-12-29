package perpustakaan.algoritma;

import perpustakaan.model.Buku;

import java.util.ArrayList;
import java.util.List;

public class Search {

    // ---------- LINEAR SEARCH (BY JUDUL) ----------
    public static List<Buku> linearSearchByJudul(List<Buku> list, String keyword) {
        List<Buku> hasil = new ArrayList<>();
        if (list == null || keyword == null) {
            return hasil;
        }
        String kataKunci = keyword.toLowerCase();
        for (Buku b : list) {
            if (b.getJudul().toLowerCase().contains(kataKunci)) {
                hasil.add(b);
            }
        }
        return hasil;
    }

    // ---------- BINARY SEARCH (BY ID) ----------
    public static int binarySearchById(List<Buku> sortedList, int targetId) {
        if (sortedList == null || sortedList.isEmpty()) {
            return -1;
        }
        int low = 0;
        int high = sortedList.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int midId = sortedList.get(mid).getId();
            if (midId == targetId) {
                return mid;
            } else if (midId < targetId) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}
