import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame {

    public LoginUI() {
        setTitle("HRIS - Mehra");
        setSize(500, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.decode("#E3F2FD"));

        JLabel mainTitle = new JLabel("Human Resource Information System");
        mainTitle.setFont(new Font("Serif", Font.BOLD, 22));
        mainTitle.setBounds(50, 20, 400, 30);
        mainTitle.setHorizontalAlignment(SwingConstants.CENTER);
        add(mainTitle);

        JLabel subTitle = new JLabel("Mehra Pvt Ltd (Payroll System)");
        subTitle.setFont(new Font("Arial", Font.BOLD, 18));
        subTitle.setBounds(150, 55, 200, 25);
        subTitle.setHorizontalAlignment(SwingConstants.CENTER);
        add(subTitle);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(80, 110, 100, 25);
        add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(200, 110, 200, 25);
        add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(80, 150, 100, 25);
        add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(200, 150, 200, 25);
        add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(200, 200, 100, 30);
        add(loginBtn);

      
        loginBtn.addActionListener(e -> {
            String username = userField.getText().trim();

            if (!username.isEmpty()) {
          
                EmployeeSession.getInstance().setEmployeeName(username);

                JOptionPane.showMessageDialog(this, "Welcome " + username + "!");
                dispose();
                new DashboardUI().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Please enter your Username!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public static void main(String[] args) {
        new LoginUI().setVisible(true);
    }
}
