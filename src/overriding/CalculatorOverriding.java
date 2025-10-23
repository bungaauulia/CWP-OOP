package overriding;

// Class utama (superclass) yang akan dioverride oleh subclass
public class CalculatorOverriding {

    // Method yang akan dioverride oleh subclass
    public String getType() {
        return "Generic Calculator";
    }

    // Method divide() dengan perilaku default
    public double divide(double a, double b) {
        if (b == 0) {
            // Default: bagi 0 menghasilkan NaN (Not a Number)
            return Double.NaN;
        }
        return a / b;
    }

    // --- Subclass (inner class) ---
    // Subclass ini MENGOVERRIDE dua method di atas
    public static class ScientificCalculator extends CalculatorOverriding {

        // Override getType() → ubah keterangan jenis kalkulator
        @Override
        public String getType() {
            return "Scientific Calculator";
        }

        // Override divide() → ubah perilaku pembagian dengan nol
        @Override
        public double divide(double a, double b) {
            if (b == 0) {
                // Di Scientific Calculator, pembagian dengan 0 → Infinity
                return Double.POSITIVE_INFINITY;
            }
            return a / b;
        }
    }
}
