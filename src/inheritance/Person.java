package inheritance;

// Superclass (orang umum)
public class Person {
    // Atribut yang akan diwariskan ke subclass
    private String name;
    private int age;

    // Konstruktor untuk menginisialisasi atribut
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method untuk menampilkan informasi dasar orang
    public String getInfo() {
        return name + " (" + age + " years old)";
    }

    // Getter (opsional, kalau nanti mau dipakai subclass)
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
