import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Passwordvalidation.PasswordStrength;
import Passwordvalidation.PasswordValidator;

public class RegisterFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField phoneNumberField;
    private JButton registerButton;
    private JLabel passwordHintLabel;

    private LoginRegisterService loginService;

    public RegisterFrame() {
        loginService = new LoginRegisterService();

        setTitle("Register");
        setSize(350, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // จัดให้อยู่กลางหน้าจอ

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Username
        panel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        panel.add(usernameField);
        panel.add(Box.createVerticalStrut(10)); // เว้นช่อง

        // Password
        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        // ข้อความเงื่อนไขรหัสผ่าน
        passwordHintLabel = new JLabel("<html><ul>" +
                "<li>Atleast 8 characters</li>" +
                "<li>Atleast 1 uppercase character (A–Z) or Atleast 1 number (0–9)</li>" +
                "</ul></html>");
        passwordHintLabel.setFont(new Font("Tahoma", Font.PLAIN, 13));
        passwordHintLabel.setForeground(new Color(0, 0, 120));
        passwordHintLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        panel.add(passwordHintLabel);
        panel.add(Box.createVerticalStrut(10));

        // Phone Number
        panel.add(new JLabel("Phone Number:"));
        phoneNumberField = new JTextField();
        panel.add(phoneNumberField);
        panel.add(Box.createVerticalStrut(10));

        // Register button
        registerButton = new JButton("Register");
        panel.add(registerButton);

        add(panel);

        // Event ปุ่ม
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleRegistration();
            }
        });
    }

    private void handleRegistration() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String phoneNumber = phoneNumberField.getText().trim();

        if (username.isEmpty() || password.isEmpty() || phoneNumber.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ตรวจสอบความแข็งแรงของรหัสผ่าน
        PasswordStrength strength = PasswordValidator.validate(password);

        if (phoneNumber.length() != 8 || strength == PasswordStrength.INVALID) {
            JOptionPane.showMessageDialog(this,
                    "Invalid phone number or password didn't has atleast 8 characters",
                    "Invalid password",
                    JOptionPane.ERROR_MESSAGE);
            return;
        } else if (phoneNumber.length() != 8 || strength == PasswordStrength.WEAK) {
            JOptionPane.showMessageDialog(this,
                    "Invalid phone number or your password is too weak. Please use a number or a uppercase letter or both",
                    "Weak password",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ✅ ถ้ารหัสผ่านดีพอ
        boolean success = loginService.registerAccount(username, password, phoneNumber);

        if (success) {
            JOptionPane.showMessageDialog(this,
                    "Register secceeded!\n\nUsername: " + username + "\nPhone: " + phoneNumber,
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            new LoginFrame().setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Username has already been used, please try another one",
                    "Register Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}