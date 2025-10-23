package abstractClass;

// Kelas abstrak: jadi dasar untuk semua hewan
// Tidak bisa dibuat objek langsung
public abstract class Animal {

    // Method abstrak: wajib dioverride oleh class turunannya
    public abstract String makeSound(String name);
}