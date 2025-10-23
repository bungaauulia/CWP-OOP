package dataStructure;

// Kelas ini berisi implementasi algoritma Bubble Sort
public class BubbleSort {

    /**
     * Method untuk melakukan bubble sort pada array integer
     * @param arr      array yang ingin diurutkan
     * @param iteration jumlah iterasi (berapa kali proses pengurutan dilakukan)
     * @return array hasil proses (setelah sejumlah iterasi)
     */
    public int[] bubbleSort(int[] arr, int iteration) {
        // Jika iterasi negatif, kembalikan array seperti semula (tidak diproses)
        if (iteration < 0) {
            return arr;
        }

        // Jika jumlah iterasi melebihi panjang array, cukup urutkan sampai selesai
        int n = arr.length;
        int maxIteration = Math.min(iteration, n - 1);

        // Lakukan proses bubble sort sebanyak 'maxIteration' kali
        for (int i = 0; i < maxIteration; i++) {
            // Proses satu iterasi bubble sort: elemen besar akan naik ke posisi akhir
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Tukar elemen jika urutan salah
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // Kembalikan array yang sudah diurutkan (pada kondisi setelah beberapa iterasi)
        return arr;
    }
}
