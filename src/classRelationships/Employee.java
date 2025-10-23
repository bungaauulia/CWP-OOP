package classRelationships;

// Subclass (mewarisi Person → inheritance)
public class Employee extends Person {
    public Employee(String name) {
        super(name); // memanggil konstruktor dari Person
    }
}
