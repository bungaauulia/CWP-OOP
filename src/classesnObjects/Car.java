package classesnObjects;

// Kelas Car mewakili objek mobil dengan atribut: brand, model, dan tahun
public class Car {
    private String brand;
    private String model;
    private int year;

    // Constructor untuk menginisialisasi atribut mobil
    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Method untuk mengembalikan informasi mobil dalam format yang rapi
    public String getCarInfo() {
        return brand + " " + model + " (" + year + ")";
    }
}
