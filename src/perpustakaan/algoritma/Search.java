package perpustakaan.algoritma;

import perpustakaan.model.Buku;

import java.util.ArrayList;
import java.util.List;

public class Search {

    // Periksa semua judul agar semua buku yang cocok masuk ke hasil.
    public static List<Buku> linearSearchByJudul(List<Buku> list, String keyword) {
        List<Buku> hasil = new ArrayList<>();
        if (list == null || keyword == null) {
            return hasil;
        }
        // Samakan huruf besar dan kecil sebelum mencocokkan potongan judul.
        String kataKunci = keyword.toLowerCase();
        for (Buku b : list) {
            if (b.getJudul().toLowerCase().contains(kataKunci)) {
                hasil.add(b);
            }
        }
        return hasil;
    }

    // Prasyarat: sortedList sudah diurutkan menaik berdasarkan ID buku.
    public static int binarySearchById(List<Buku> sortedList, int targetId) {
        if (sortedList == null || sortedList.isEmpty()) {
            return -1;
        }
        int low = 0;
        int high = sortedList.size() - 1;
        // Bandingkan dengan elemen tengah untuk membuang separuh rentang setiap langkah.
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
        // Rentang habis tanpa menemukan ID target.
        return -1;
    }
}
