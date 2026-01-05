import javax.swing.*;
import java.awt.*;

public class PayrollUI extends JFrame {

    public PayrollUI() {
       
        setTitle("Payroll Management");
        setSize(1000, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.decode("#E8F5E9"));

        JLabel empNameLabel = new JLabel("Employee: " + EmployeeSession.getInstance().getEmployeeName());
        empNameLabel.setFont(new Font("Arial", Font.BOLD, 18));
        empNameLabel.setBounds(50, 20, 400, 30);
        add(empNameLabel);

        JLabel title = new JLabel("Payroll Calculator");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(400, 60, 300, 40);
        add(title);

    
        JLabel salaryLabel = new JLabel("Base Salary:");
        salaryLabel.setBounds(300, 150, 100, 30);
        add(salaryLabel);

        JTextField salaryField = new JTextField();
        salaryField.setBounds(400, 150, 200, 30);
        add(salaryField);

      
        JLabel bonusLabel = new JLabel("Bonus:");
        bonusLabel.setBounds(300, 200, 100, 30);
        add(bonusLabel);

        JTextField bonusField = new JTextField();
        bonusField.setBounds(400, 200, 200, 30);
        add(bonusField);

   
        JLabel deductionLabel = new JLabel("Deductions:");
        deductionLabel.setBounds(300, 250, 100, 30);
        add(deductionLabel);

        JTextField deductionField = new JTextField();
        deductionField.setBounds(400, 250, 200, 30);
        add(deductionField);

    
        JButton calcBtn = new JButton("Calculate Net Salary");
        calcBtn.setBounds(400, 320, 200, 40);
        add(calcBtn);

        JLabel resultLabel = new JLabel("Net Salary: ");
        resultLabel.setBounds(400, 380, 300, 30);
        add(resultLabel);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(50, 500, 100, 30);
        add(backBtn);


        JButton viewDetailsBtn = new JButton("View Employee Details");
        viewDetailsBtn.setBounds(750, 500, 200, 30);
        add(viewDetailsBtn);

        calcBtn.addActionListener(e -> {
            try {
                double base = Double.parseDouble(salaryField.getText());
                double bonus = Double.parseDouble(bonusField.getText());
                double deduction = Double.parseDouble(deductionField.getText());

                double net = PayrollCalculator.getInstance().calculate(base, bonus, deduction);


                EmployeeSession session = EmployeeSession.getInstance();
                session.setBaseSalary(base);
                session.setBonus(bonus);
                session.setDeduction(deduction);
                session.setNetSalary(net);

                resultLabel.setText("Net Salary: Rs. " + net);
                Logger.getInstance().log("Payroll calculated for " + session.getEmployeeName());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

   
        backBtn.addActionListener(e -> {
            dispose(); 
            new DashboardUI().setVisible(true); 
        });

       
        viewDetailsBtn.addActionListener(e -> {
            dispose(); 
            new EmployeeDetailsUI().setVisible(true); 
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PayrollUI().setVisible(true));
    }
}
