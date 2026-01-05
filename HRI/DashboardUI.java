import javax.swing.*;
import java.awt.*;

public class DashboardUI extends JFrame {
    public DashboardUI() {
        setTitle("Dashboard - HRIS Mehra");
        setSize(1000, 600); 
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.decode("#E1F5FE"));

        JLabel welcome = new JLabel("Welcome, " + EmployeeSession.getInstance().getEmployeeName());
        welcome.setFont(new Font("Arial", Font.BOLD, 26));
        welcome.setBounds(350, 40, 400, 40);
        welcome.setHorizontalAlignment(SwingConstants.CENTER);
        add(welcome);


        JButton payrollBtn = new JButton("Payroll Calculator");
        payrollBtn.setFont(new Font("Arial", Font.PLAIN, 18));
        payrollBtn.setBounds(400, 150, 250, 60);
        add(payrollBtn);

    
        JButton detailsBtn = new JButton("View Employee Details");
        detailsBtn.setFont(new Font("Arial", Font.PLAIN, 18));
        detailsBtn.setBounds(400, 250, 250, 60);
        add(detailsBtn);


        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("Arial", Font.PLAIN, 16));
        logoutBtn.setBounds(420, 380, 200, 50);
        add(logoutBtn);

 
        payrollBtn.addActionListener(e -> {
            dispose();
            new PayrollUI().setVisible(true);
        });

        detailsBtn.addActionListener(e -> {
            dispose();
            new EmployeeDetailsUI().setVisible(true);
        });

        logoutBtn.addActionListener(e -> {
            EmployeeSession.getInstance().setEmployeeName(null);
            dispose();
            new LoginUI().setVisible(true);
        });
    }
}
