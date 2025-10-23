package encapsulation;

// Kelas Student menerapkan konsep ENCAPSULATION
// dengan menggunakan atribut private dan akses lewat getter/setter
public class Student {
    // Atribut private (tidak bisa diakses langsung dari luar class)
    private String name;
    private int age;

    // Konstruktor untuk menginisialisasi nilai name dan age
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter untuk mengakses nilai name (read-only dari luar)
    public String getName() {
        return name;
    }

    // Getter untuk mengakses nilai age
    public int getAge() {
        return age;
    }

    // Setter untuk mengubah nilai age (write dari luar class)
    public void setAge(int age) {
        this.age = age;
    }
}

