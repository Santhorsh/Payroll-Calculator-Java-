public class EmployeeSession {
    private static EmployeeSession instance;

    private String employeeId = "EMP-01";  
    private String employeeName = "Unknown";
    private double baseSalary;
    private double bonus;
    private double deduction;
    private double netSalary;

    private EmployeeSession() {}

    public static EmployeeSession getInstance() {
        if (instance == null) {
            instance = new EmployeeSession();
        }
        return instance;
    }


    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String id) { this.employeeId = id; }

    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String name) { this.employeeName = name; }

    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double base) { this.baseSalary = base; }

    public double getBonus() { return bonus; }
    public void setBonus(double bonus) { this.bonus = bonus; }

    public double getDeduction() { return deduction; }
    public void setDeduction(double deduction) { this.deduction = deduction; }

    public double getNetSalary() { return netSalary; }
    public void setNetSalary(double netSalary) { this.netSalary = netSalary; }
}
