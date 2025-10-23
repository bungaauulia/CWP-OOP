package overloading;

// Class Calculator menerapkan konsep METHOD OVERLOADING
// dengan beberapa versi method 'add' yang memiliki parameter berbeda
public class Calculator {

    // Method 1: menjumlahkan dua bilangan integer
    public int add(int a, int b) {
        return a + b;
    }

    // Method 2: menjumlahkan dua bilangan double
    public double add(double a, double b) {
        return a + b;
    }

    // Method 3: menjumlahkan tiga bilangan integer
    public int add(int a, int b, int c) {
        return a + b + c;
    }
}
