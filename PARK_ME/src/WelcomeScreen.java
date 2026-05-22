import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class WelcomeScreen extends JFrame {

    private JButton adminButton;
    private JButton userButton;
    private JButton registerButton;

    public static String selectedRole;

    public WelcomeScreen() {

        setTitle("Welcome To The PARK ME");
        setSize(1080, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ================= MAIN BACKGROUND PANEL =================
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

                // Dark Blue Gradient Background
                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(5, 10, 30),
                        width, height, new Color(20, 40, 90));

                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, width, height);

                // Left Blue Glow
                g2d.setColor(new Color(0, 180, 255, 90));
                g2d.fillOval(-120, -80, 400, 400);

                // Right Purple Glow
                g2d.setColor(new Color(170, 0, 255, 70));
                g2d.fillOval(width - 350, height - 300, 450, 450);

                // Center Soft Glow
                g2d.setColor(new Color(255, 255, 255, 20));
                g2d.fillOval(width / 2 - 200, height / 2 - 200, 400, 400);

                // Decorative Small Circles
                g2d.setColor(new Color(255, 255, 255, 18));
                g2d.fillOval(120, 120, 80, 80);

                g2d.setColor(new Color(255, 255, 255, 10));
                g2d.fillOval(850, 130, 120, 120);

                g2d.setColor(new Color(255, 255, 255, 10));
                g2d.fillOval(180, 520, 150, 150);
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

                // Main Glass
                g2d.setColor(new Color(255, 255, 255, 28));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 45, 45);

                // Soft White Overlay
                GradientPaint overlay = new GradientPaint(
                        0, 0,
                        new Color(255, 255, 255, 60),
                        0, getHeight(),
                        new Color(255, 255, 255, 5));

                g2d.setPaint(overlay);

                g2d.fillRoundRect(
                        0,
                        0,
                        getWidth(),
                        getHeight(),
                        45,
                        45);

                // Border
                g2d.setStroke(new BasicStroke(1.8f));
                g2d.setColor(new Color(255, 255, 255, 100));

                g2d.drawRoundRect(
                        0,
                        0,
                        getWidth() - 1,
                        getHeight() - 1,
                        45,
                        45);

                // Top Shine
                GradientPaint topGlow = new GradientPaint(
                        0, 0,
                        new Color(255, 255, 255, 70),
                        0, getHeight() / 2,
                        new Color(255, 255, 255, 0));

                g2d.setPaint(topGlow);

                g2d.fillRoundRect(
                        0,
                        0,
                        getWidth(),
                        getHeight() / 2,
                        45,
                        45);

                g2d.dispose();
            }
        };

        glassPanel.setOpaque(false);
        glassPanel.setLayout(null);

        // ================= CENTER THE PANEL =================
        int panelWidth = 500;
        int panelHeight = 540;

        glassPanel.setBounds(
                (1080 - panelWidth) / 2,
                (720 - panelHeight) / 2,
                panelWidth,
                panelHeight);

        // ================= ICON =================
        JLabel iconLabel = new JLabel("🅿", SwingConstants.CENTER);

        iconLabel.setBounds(0, 20, 500, 50);

        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 42));

        iconLabel.setForeground(new Color(220, 240, 255));

        glassPanel.add(iconLabel);

        // ================= TITLE =================
        JLabel titleLabel = new JLabel(
                "WELCOME TO PARK ME",
                SwingConstants.CENTER);

        titleLabel.setBounds(0, 80, 500, 45);

        titleLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 28));

        titleLabel.setForeground(
                new Color(240, 245, 255));

        glassPanel.add(titleLabel);

        // ================= SUBTITLE =================
        JLabel subTitle = new JLabel(
                "Smart Parking Management System",
                SwingConstants.CENTER);

        subTitle.setBounds(0, 125, 500, 30);

        subTitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 16));

        subTitle.setForeground(
                new Color(220, 220, 220));

        glassPanel.add(subTitle);

        // ================= LINE =================
        JSeparator separator = new JSeparator();

        separator.setBounds(100, 170, 300, 10);

        separator.setForeground(new Color(255, 255, 255, 120));

        glassPanel.add(separator);

        // ================= BUTTONS =================
        adminButton = createModernButton(
                "Login as Admin", 210);

        userButton = createModernButton(
                "Login as User", 290);

        registerButton = createModernButton(
                "Create New Account", 390);

        glassPanel.add(adminButton);
        glassPanel.add(userButton);
        glassPanel.add(registerButton);

        // ================= FOOTER =================
        JLabel footer = new JLabel(
                "© 2026 Parking Management System",
                SwingConstants.CENTER);

        footer.setBounds(0, 490, 500, 25);

        footer.setFont(
                new Font("Segoe UI", Font.PLAIN, 12));

        footer.setForeground(
                new Color(210, 210, 210));

        glassPanel.add(footer);

        // Add Glass Panel
        mainPanel.add(glassPanel);

        // ================= ACTIONS =================

        adminButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                selectedRole = "admin";

                new LoginScreen().setVisible(true);

                dispose();
            }
        });

        userButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                selectedRole = "user";

                new LoginScreen().setVisible(true);

                dispose();
            }
        });

        registerButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                new RegisterScreen().setVisible(true);

                dispose();
            }
        });
    }

    // ================= MODERN BUTTON =================
    private JButton createModernButton(String text, int y) {

        JButton button = new JButton(text) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2d = (Graphics2D) g.create();

                g2d.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                GradientPaint gp = new GradientPaint(
                        0, 0,
                        new Color(0, 140, 255, 180),
                        getWidth(), getHeight(),
                        new Color(120, 0, 255, 180));

                g2d.setPaint(gp);

                g2d.fillRoundRect(
                        0,
                        0,
                        getWidth(),
                        getHeight(),
                        25,
                        25);

                // Glass Overlay
                g2d.setColor(new Color(255, 255, 255, 35));

                g2d.fillRoundRect(
                        0,
                        0,
                        getWidth(),
                        getHeight() / 2,
                        25,
                        25);

                g2d.dispose();

                super.paintComponent(g);
            }
        };

        button.setBounds(110, y, 280, 55);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 16));

        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setContentAreaFilled(false);

        button.setBorderPainted(false);

        button.setOpaque(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        // Hover Animation
        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                button.setForeground(
                        new Color(220, 240, 255));

                button.setBounds(
                        button.getX() - 5,
                        button.getY() - 2,
                        290,
                        60);
            }

            @Override
            public void mouseExited(MouseEvent e) {

                button.setForeground(Color.WHITE);

                button.setBounds(
                        110,
                        y,
                        280,
                        55);
            }
        });

        return button;
    }

    // ================= MAIN METHOD =================
    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {

                new WelcomeScreen().setVisible(true);
            }
        });
    }
}