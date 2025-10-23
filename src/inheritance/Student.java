package inheritance;

// Subclass yang mewarisi dari Person
public class Student extends Person {
    // Atribut tambahan khusus untuk Student
    private String studentId;

    // Konstruktor yang memanggil konstruktor superclass dengan super()
    public Student(String name, int age, String studentId) {
        super(name, age); // memanggil konstruktor milik Person
        this.studentId = studentId;
    }

    // Method baru (tambahan dari subclass)
    public String getStudentId() {
        return studentId;
    }
}