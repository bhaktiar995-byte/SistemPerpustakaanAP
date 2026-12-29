package perpustakaan.algoritma;

import perpustakaan.model.Buku;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Sortir {

    // Merge sort membagi rentang menjadi dua, lalu menggabungkan hasil yang sudah urut.
    public static void mergeSortByTahun(List<Buku> list) {
        if (list == null || list.size() <= 1) {
            return;
        }
        mergeSortByTahun(list, 0, list.size() - 1);
    }

    public static void mergeSortByTahun(List<Buku> list, int left, int right) {
        // Rentang satu elemen sudah urut, sehingga rekursi berhenti.
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSortByTahun(list, left, mid);
            mergeSortByTahun(list, mid + 1, right);
            merge(list, left, mid, right);
        }
    }

    private static void merge(List<Buku> list, int left, int mid, int right) {
        List<Buku> temp = new ArrayList<>();
        int i = left;
        int j = mid + 1;

        // Ambil tahun terkecil dari kedua bagian. Jika sama, dahulukan bagian kiri.
        while (i <= mid && j <= right) {
            if (list.get(i).getTahun() <= list.get(j).getTahun()) {
                temp.add(list.get(i++));
            } else {
                temp.add(list.get(j++));
            }
        }
        // Setelah satu bagian habis, salin sisa bagian lain dan tulis hasil ke list.
        while (i <= mid) {
            temp.add(list.get(i++));
        }
        while (j <= right) {
            temp.add(list.get(j++));
        }

        for (int k = 0; k < temp.size(); k++) {
            list.set(left + k, temp.get(k));
        }
    }

    // Comparator menentukan kunci pengurutan: ID atau jumlah halaman.
    public static void insertionSortById(List<Buku> list) {
        insertionSort(list, Comparator.comparingInt(b -> b.getId()));
    }

    public static void insertionSortByHalaman(List<Buku> list) {
        insertionSort(list, Comparator.comparingInt(b -> b.getHalaman()));
    }

    private static void insertionSort(List<Buku> list, Comparator<Buku> comparator) {
        if (list == null || list.size() <= 1) {
            return;
        }
        for (int i = 1; i < list.size(); i++) {
            // Bagian sebelum i sudah urut. Geser elemen yang lebih besar dari key.
            Buku key = list.get(i);
            int j = i - 1;
            while (j >= 0 && comparator.compare(list.get(j), key) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            // Sisipkan key ke posisi kosong setelah pergeseran.
            list.set(j + 1, key);
        }
    }
}
