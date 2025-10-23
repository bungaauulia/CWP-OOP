package dataStructure;

// Kelas ini berisi implementasi algoritma Selection Sort
public class SelectionSort {

    /**
     * Method untuk melakukan selection sort pada array integer
     * @param arr array yang ingin diurutkan
     * @param iteration jumlah iterasi (berapa kali langkah pengurutan dilakukan)
     * @return array hasil proses (setelah sejumlah iterasi)
     */
    public int[] selectionSort(int[] arr, int iteration) {
        int n = arr.length;

        // Jika iterasi negatif, langsung kembalikan array tanpa perubahan
        if (iteration < 0) {
            return arr;
        }

        // Batasi jumlah iterasi maksimum agar tidak lebih dari n-1
        int maxIteration = Math.min(iteration, n - 1);

        // Proses selection sort
        // Di setiap iterasi, kita mencari nilai terkecil dan menukarnya ke posisi depan
        for (int i = 0; i < maxIteration; i++) {
            int minIndex = i; // indeks elemen terkecil sementara

            // Cari nilai terkecil dari sisa array (dari i+1 sampai akhir)
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j; // update posisi terkecil
                }
            }

            // Tukar elemen posisi i dengan elemen posisi minIndex
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        // Kembalikan array hasil pengurutan
        return arr;
    }
}
