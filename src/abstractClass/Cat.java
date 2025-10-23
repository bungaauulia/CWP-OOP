package abstractClass;

// Subclass dari Animal
// Mengimplementasikan method makeSound()
public class Cat extends Animal {

    @Override
    public String makeSound(String name) {
        return name + " says Meow!";
    }
}
