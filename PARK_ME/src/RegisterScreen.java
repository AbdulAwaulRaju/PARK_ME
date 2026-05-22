import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class RegisterScreen extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox; 
    private JButton registerButton;

    public RegisterScreen() {
        setTitle("Register New Account");
        setSize(1080, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null); 

        JLabel titleLabel = new JLabel("Create New Account");
        titleLabel.setBounds(400, 60, 400, 30);
        titleLabel.setFont(titleLabel.getFont().deriveFont(24.0f));
        add(titleLabel);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(400, 150, 80, 25);
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(500, 150, 165, 25);
        add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(400, 200, 80, 25);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(500, 200, 165, 25);
        add(passwordField);
        

        JLabel defaultRoleLabel = new JLabel("Registering as: User"); 
        defaultRoleLabel.setBounds(400, 250, 200, 25);
        add(defaultRoleLabel);
        


        registerButton = new JButton("Register");
        registerButton.setBounds(500, 300, 80, 25);
        add(registerButton);
        
        JButton backButton = new JButton("Back");
        backButton.setBounds(400, 300, 80, 25);
        backButton.addActionListener(e -> {
            new WelcomeScreen().setVisible(true);
            dispose();
        });
        add(backButton);

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerUser();
            }
        });
    }

    private void registerUser() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        

        String role = "user"; 
      

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username and Password cannot be empty!");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement("SELECT user_id FROM users WHERE username = ?");
             PreparedStatement insertStmt = conn.prepareStatement("INSERT INTO users (username, password, role) VALUES (?, ?, ?)")
        ) {
            
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Username already exists. Please choose a different one.");
            } else {
                insertStmt.setString(1, username);
                insertStmt.setString(2, password);
                insertStmt.setString(3, role); // এখানে ফিক্সড 'user' রোল ব্যবহার করা হলো
                int rowsAffected = insertStmt.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Registration Successful! You can now log in.");
                    new WelcomeScreen().setVisible(true);
                    dispose();
                }
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "A database error occurred during registration: " + ex.getMessage(), 
                "Registration Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}