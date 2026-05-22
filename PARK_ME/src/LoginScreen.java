import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginScreen extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginScreen() {

        setTitle("Login - PARK ME");
        setSize(1080, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ================= MAIN PANEL =================
        JPanel mainPanel = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2d = (Graphics2D) g;

                g2d.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                int width = getWidth();
                int height = getHeight();

                // Background Gradient
                GradientPaint gradient = new GradientPaint(
                        0, 0,
                        new Color(5, 10, 30),
                        width, height,
                        new Color(20, 40, 90));

                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, width, height);

                // Blue Glow
                g2d.setColor(new Color(0, 180, 255, 80));
                g2d.fillOval(-100, -80, 400, 400);

                // Purple Glow
                g2d.setColor(new Color(170, 0, 255, 70));
                g2d.fillOval(width - 350, height - 250, 450, 450);

                // Center Glow
                g2d.setColor(new Color(255, 255, 255, 15));
                g2d.fillOval(width / 2 - 150, height / 2 - 150, 300, 300);
            }
        };

        mainPanel.setLayout(null);
        setContentPane(mainPanel);

        // ================= GLASS PANEL =================
        JPanel glassPanel = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2d = (Graphics2D) g.create();

                g2d.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                // Glass Background
                g2d.setColor(new Color(255, 255, 255, 25));

                g2d.fillRoundRect(
                        0,
                        0,
                        getWidth(),
                        getHeight(),
                        40,
                        40);

                // Top Glow
                GradientPaint topGlow = new GradientPaint(
                        0, 0,
                        new Color(255, 255, 255, 60),
                        0, getHeight() / 2,
                        new Color(255, 255, 255, 0));

                g2d.setPaint(topGlow);

                g2d.fillRoundRect(
                        0,
                        0,
                        getWidth(),
                        getHeight() / 2,
                        40,
                        40);

                // Border
                g2d.setStroke(new BasicStroke(1.5f));

                g2d.setColor(new Color(255, 255, 255, 100));

                g2d.drawRoundRect(
                        0,
                        0,
                        getWidth() - 1,
                        getHeight() - 1,
                        40,
                        40);

                g2d.dispose();
            }
        };

        glassPanel.setOpaque(false);
        glassPanel.setLayout(null);

        glassPanel.setBounds(340, 110, 400, 470);

        // ================= ICON =================
        JLabel iconLabel = new JLabel("🔐", SwingConstants.CENTER);

        iconLabel.setBounds(0, 20, 400, 50);

        iconLabel.setFont(
                new Font("Segoe UI Emoji", Font.PLAIN, 40));

        glassPanel.add(iconLabel);

        // ================= TITLE =================
        JLabel titleLabel = new JLabel(
                "LOGIN",
                SwingConstants.CENTER);

        titleLabel.setBounds(0, 80, 400, 40);

        titleLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 30));

        titleLabel.setForeground(
                new Color(240, 245, 255));

        glassPanel.add(titleLabel);

        // ================= ROLE =================
        JLabel roleLabel = new JLabel(
                "Login as " + WelcomeScreen.selectedRole.toUpperCase(),
                SwingConstants.CENTER);

        roleLabel.setBounds(0, 120, 400, 30);

        roleLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 16));

        roleLabel.setForeground(
                new Color(220, 220, 220));

        glassPanel.add(roleLabel);

        // ================= USERNAME =================
        JLabel usernameLabel = new JLabel("Username");

        usernameLabel.setBounds(60, 190, 100, 25);

        usernameLabel.setForeground(Color.WHITE);

        usernameLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 15));

        glassPanel.add(usernameLabel);

        usernameField = new JTextField();

        usernameField.setBounds(60, 220, 280, 40);

        usernameField.setFont(
                new Font("Segoe UI", Font.PLAIN, 15));

        usernameField.setBorder(
                BorderFactory.createEmptyBorder(5, 10, 5, 10));

        glassPanel.add(usernameField);

        // ================= PASSWORD =================
        JLabel passwordLabel = new JLabel("Password");

        passwordLabel.setBounds(60, 280, 100, 25);

        passwordLabel.setForeground(Color.WHITE);

        passwordLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 15));

        glassPanel.add(passwordLabel);

        passwordField = new JPasswordField();

        passwordField.setBounds(60, 310, 280, 40);

        passwordField.setFont(
                new Font("Segoe UI", Font.PLAIN, 15));

        passwordField.setBorder(
                BorderFactory.createEmptyBorder(5, 10, 5, 10));

        glassPanel.add(passwordField);

        // ================= LOGIN BUTTON =================
        loginButton = createModernButton("LOGIN", 370);

        glassPanel.add(loginButton);

        // ================= BACK BUTTON =================
        JButton backButton = createSecondaryButton("BACK", 425);

        glassPanel.add(backButton);

        // Add glass panel
        mainPanel.add(glassPanel);

        // ================= ACTIONS =================

        loginButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                authenticateUser();
            }
        });

        backButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                new WelcomeScreen().setVisible(true);

                dispose();
            }
        });
    }

    // ================= LOGIN BUTTON =================
    private JButton createModernButton(String text, int y) {

        JButton button = new JButton(text);

        button.setBounds(60, y, 280, 45);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 16));

        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setContentAreaFilled(false);

        button.setOpaque(true);

        button.setBackground(new Color(0, 140, 255));

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                button.setBackground(
                        new Color(80, 170, 255));
            }

            @Override
            public void mouseExited(MouseEvent e) {

                button.setBackground(
                        new Color(0, 140, 255));
            }
        });

        return button;
    }

    // ================= BACK BUTTON =================
    private JButton createSecondaryButton(String text, int y) {

        JButton button = new JButton(text);

        button.setBounds(60, y, 280, 40);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 14));

        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setContentAreaFilled(false);

        button.setBorder(
                BorderFactory.createLineBorder(
                        new Color(255, 255, 255, 120),
                        1,
                        true));

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                button.setForeground(
                        new Color(180, 220, 255));
            }

            @Override
            public void mouseExited(MouseEvent e) {

                button.setForeground(Color.WHITE);
            }
        });

        return button;
    }

    // ================= LOGIN FUNCTION =================
    private void authenticateUser() {

        String username = usernameField.getText();

        String password =
                new String(passwordField.getPassword());

        String selectedRole =
                WelcomeScreen.selectedRole;

        try (
                Connection conn =
                        DatabaseConnection.getConnection();

                PreparedStatement stmt =
                        conn.prepareStatement(
                                "SELECT role FROM users WHERE username = ? AND password = ?")
        ) {

            stmt.setString(1, username);

            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                String role = rs.getString("role");

                if (selectedRole.equals(role)) {

                    if ("admin".equals(role)) {

                        new AdminScreen().setVisible(true);

                    } else {

                        new UserScreen().setVisible(true);
                    }

                    dispose();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Role mismatch! Select correct login type.");
                }

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid username or password");
            }

        } catch (SQLException ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + ex.getMessage(),
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}