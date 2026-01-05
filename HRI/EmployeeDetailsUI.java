import javax.swing.*;
import java.awt.*;

public class EmployeeDetailsUI extends JFrame {
    public EmployeeDetailsUI() {
        setTitle("Employee Details");
        setSize(600, 550);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.decode("#E3F2FD"));

        JLabel title = new JLabel("Employee Details");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setBounds(200, 20, 300, 40);
        add(title);

        EmployeeSession session = EmployeeSession.getInstance();

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(100, 100, 100, 30);
        add(nameLabel);

        JTextField nameField = new JTextField(session.getEmployeeName());
        nameField.setBounds(250, 100, 200, 30);
        add(nameField);

        JLabel idLabel = new JLabel("Employee ID:");
        idLabel.setBounds(100, 150, 100, 30);
        add(idLabel);

        JTextField idField = new JTextField(session.getEmployeeId());
        idField.setBounds(250, 150, 200, 30);
        idField.setEditable(false);
        add(idField);

        JLabel baseLabel = new JLabel("Base Salary:");
        baseLabel.setBounds(100, 200, 100, 30);
        add(baseLabel);

        JTextField baseField = new JTextField("Rs. " + session.getBaseSalary());
        baseField.setBounds(250, 200, 200, 30);
        baseField.setEditable(false);
        add(baseField);

        JLabel bonusLabel = new JLabel("Bonus:");
        bonusLabel.setBounds(100, 250, 100, 30);
        add(bonusLabel);

        JTextField bonusField = new JTextField("Rs. " + session.getBonus());
        bonusField.setBounds(250, 250, 200, 30);
        bonusField.setEditable(false);
        add(bonusField);

        JLabel deductionLabel = new JLabel("Deduction:");
        deductionLabel.setBounds(100, 300, 100, 30);
        add(deductionLabel);

        JTextField deductionField = new JTextField("Rs. " + session.getDeduction());
        deductionField.setBounds(250, 300, 200, 30);
        deductionField.setEditable(false);
        add(deductionField);

        JLabel salaryLabel = new JLabel("Net Salary:");
        salaryLabel.setBounds(100, 350, 100, 30);
        add(salaryLabel);

        JTextField salaryField = new JTextField("Rs. " + session.getNetSalary());
        salaryField.setBounds(250, 350, 200, 30);
        salaryField.setEditable(false);
        add(salaryField);

        JButton updateBtn = new JButton("Update Name");
        updateBtn.setBounds(250, 420, 150, 30);
        add(updateBtn);

        updateBtn.addActionListener(e -> {
            String newName = nameField.getText().trim();
            if (!newName.isEmpty()) {
                session.setEmployeeName(newName);
                JOptionPane.showMessageDialog(this, "Name updated!");
                Logger.getInstance().log("Name updated to " + newName);
            } else {
                JOptionPane.showMessageDialog(this, "Name cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(100, 420, 100, 30);
        add(backBtn);

        backBtn.addActionListener(e -> {
            dispose();
            new DashboardUI().setVisible(true);
        });

  
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(420, 420, 100, 30);
        add(logoutBtn);

        logoutBtn.addActionListener(e -> {

            session.setEmployeeName(null);
            session.setEmployeeId(null);
            session.setBaseSalary(0);
            session.setBonus(0);
            session.setDeduction(0);
            session.setNetSalary(0);

            Logger.getInstance().log("User logged out");

            dispose();
            new LoginUI().setVisible(true);
        });
    }
}
