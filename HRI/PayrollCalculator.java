public class PayrollCalculator {
    private static PayrollCalculator instance;

    private PayrollCalculator() {}

    public static PayrollCalculator getInstance() {
        if (instance == null) {
            instance = new PayrollCalculator();
        }
        return instance;
    }

    public double calculate(double base, double bonus, double deduction) {
        return base + bonus - deduction;
    }
}
