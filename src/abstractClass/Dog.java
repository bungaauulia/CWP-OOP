package abstractClass;

// Kelas Dog adalah turunan dari Animal
// Mengimplementasikan (override) method makeSound()
public class Dog extends Animal {

    @Override
    public String makeSound(String name) {
        // Mengembalikan string sesuai perilaku anjing
        return name + " says Woof!";
    }
}
