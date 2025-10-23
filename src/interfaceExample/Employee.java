package interfaceExample;

// Employee mengimplementasikan interface Payable
public class Employee implements Payable {
    // Atribut untuk menyimpan gaji karyawan
    private double salary;

    // Konstruktor untuk inisialisasi data
    public Employee(double salary) {
        this.salary = salary;
    }

    // Implementasi method dari interface Payable
    @Override
    public double getPaymentAmount() {
        return salary;
    }
}
