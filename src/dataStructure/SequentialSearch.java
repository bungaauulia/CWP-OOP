package dataStructure;

// Kelas ini berisi implementasi algoritma pencarian berurutan (sequential search)
public class SequentialSearch {

    /**
     * Method untuk melakukan pencarian berurutan (linear search)
     * @param arr array tempat pencarian dilakukan
     * @param target nilai yang dicari
     * @return array dua elemen: 
     *         [0] = indeks posisi target (atau -1 jika tidak ditemukan)
     *         [1] = jumlah iterasi/pembandingan yang dilakukan
     */
    public int[] sequentialSearch(int[] arr, int target) {
        int indexFound = -1; // Menyimpan posisi jika nilai ditemukan (default: -1 = tidak ditemukan)
        int iteration = 0;   // Menghitung berapa kali perbandingan dilakukan

        // Lakukan pencarian dari indeks awal sampai akhir
        for (int i = 0; i < arr.length; i++) {
            iteration++; // Setiap kali membandingkan, iterasi bertambah

            // Jika elemen ditemukan
            if (arr[i] == target) {
                indexFound = i; // Simpan indeks posisi ditemukan
                break;          // Hentikan pencarian setelah ketemu
            }
        }

        // Kembalikan hasil pencarian berupa array {indexDitemukan, jumlahIterasi}
        return new int[] { indexFound, iteration };
    }
}
