import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UserScreen extends JFrame {

    private JButton viewSlotsButton;
    private JButton entryVehicleButton;
    private JButton exitVehicleButton;
    private JButton logoutButton;

    private JScrollPane scrollPane;

    public UserScreen() {

        setTitle("User Dashboard");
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

        // ================= SIDEBAR PANEL =================
        JPanel sidePanel = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2d = (Graphics2D) g.create();

                g2d.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(new Color(255, 255, 255, 25));

                g2d.fillRoundRect(
                        0,
                        0,
                        getWidth(),
                        getHeight(),
                        35,
                        35);

                g2d.setColor(new Color(255, 255, 255, 90));

                g2d.drawRoundRect(
                        0,
                        0,
                        getWidth() - 1,
                        getHeight() - 1,
                        35,
                        35);

                g2d.dispose();
            }
        };

        sidePanel.setOpaque(false);
        sidePanel.setLayout(null);

        sidePanel.setBounds(40, 40, 280, 600);

        // ================= TITLE =================
        JLabel titleLabel = new JLabel(
                "USER PANEL",
                SwingConstants.CENTER);

        titleLabel.setBounds(0, 40, 280, 40);

        titleLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 28));

        titleLabel.setForeground(
                new Color(240, 245, 255));

        sidePanel.add(titleLabel);

        JLabel subLabel = new JLabel(
                "Parking Management System",
                SwingConstants.CENTER);

        subLabel.setBounds(0, 80, 280, 25);

        subLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 14));

        subLabel.setForeground(
                new Color(220, 220, 220));

        sidePanel.add(subLabel);

        // ================= BUTTONS =================
        viewSlotsButton = createModernButton(
                "View Available Slots", 160);

        entryVehicleButton = createModernButton(
                "Entry Vehicle", 250);

        exitVehicleButton = createModernButton(
                "Exit Vehicle", 340);

        logoutButton = createLogoutButton(
                "Logout", 500);

        sidePanel.add(viewSlotsButton);
        sidePanel.add(entryVehicleButton);
        sidePanel.add(exitVehicleButton);
        sidePanel.add(logoutButton);

        // ================= CONTENT PANEL =================
        JPanel contentPanel = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2d = (Graphics2D) g.create();

                g2d.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(new Color(255, 255, 255, 20));

                g2d.fillRoundRect(
                        0,
                        0,
                        getWidth(),
                        getHeight(),
                        35,
                        35);

                g2d.setColor(new Color(255, 255, 255, 70));

                g2d.drawRoundRect(
                        0,
                        0,
                        getWidth() - 1,
                        getHeight() - 1,
                        35,
                        35);

                g2d.dispose();
            }
        };

        contentPanel.setOpaque(false);
        contentPanel.setLayout(null);

        contentPanel.setBounds(360, 40, 660, 600);

        JLabel dashboardLabel = new JLabel(
                "Welcome, User!",
                SwingConstants.CENTER);

        dashboardLabel.setBounds(0, 30, 660, 40);

        dashboardLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 30));

        dashboardLabel.setForeground(
                Color.WHITE);

        contentPanel.add(dashboardLabel);

        JLabel infoLabel = new JLabel(
                "Manage your parking vehicles easily",
                SwingConstants.CENTER);

        infoLabel.setBounds(0, 70, 660, 30);

        infoLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 16));

        infoLabel.setForeground(
                new Color(220, 220, 220));

        contentPanel.add(infoLabel);

        // Add Panels
        mainPanel.add(sidePanel);
        mainPanel.add(contentPanel);

        // ================= ACTIONS =================
        viewSlotsButton.addActionListener(e ->
                viewAvailableSlots(contentPanel));

        entryVehicleButton.addActionListener(e ->
                entryVehicle());

        exitVehicleButton.addActionListener(e ->
                exitVehicle());

        logoutButton.addActionListener(e ->
                logout());
    }

    // ================= MODERN BUTTON =================
    private JButton createModernButton(String text, int y) {

        JButton button = new JButton(text);

        button.setBounds(35, y, 210, 50);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 15));

        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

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

    // ================= LOGOUT BUTTON =================
    private JButton createLogoutButton(String text, int y) {

        JButton button = new JButton(text);

        button.setBounds(35, y, 210, 45);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 15));

        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setBackground(new Color(220, 53, 69));

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // ================= VIEW AVAILABLE SLOTS =================
    private void viewAvailableSlots(JPanel contentPanel) {

        try (
                Connection conn = DatabaseConnection.getConnection();

                Statement stmt = conn.createStatement();

                ResultSet rs = stmt.executeQuery(
                        "SELECT id, type FROM slots WHERE status='available'")
        ) {

            String[] columnNames = {"Slot ID", "Type"};

            DefaultTableModel model =
                    new DefaultTableModel(columnNames, 0);

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("type")
                });
            }

            JTable table = new JTable(model);

            table.setRowHeight(35);

            table.setFont(
                    new Font("Segoe UI", Font.PLAIN, 14));

            table.getTableHeader().setFont(
                    new Font("Segoe UI", Font.BOLD, 15));

            if (scrollPane != null) {

                contentPanel.remove(scrollPane);
            }

            scrollPane = new JScrollPane(table);

            scrollPane.setBounds(40, 130, 580, 400);

            contentPanel.add(scrollPane);

            contentPanel.repaint();
            contentPanel.revalidate();

        } catch (SQLException ex) {

            ex.printStackTrace();
        }
    }

    // ================= ENTRY VEHICLE =================
    private void entryVehicle() {

        String vehicleType =
                JOptionPane.showInputDialog(
                        this,
                        "Enter vehicle type (car/bike):");

        if (vehicleType == null ||
                vehicleType.trim().isEmpty()) {

            return;
        }

        String licensePlate =
                JOptionPane.showInputDialog(
                        this,
                        "Enter license plate:");

        if (licensePlate == null ||
                licensePlate.trim().isEmpty()) {

            return;
        }

        String slotInput =
                JOptionPane.showInputDialog(
                        this,
                        "Enter slot ID:");

        if (slotInput == null ||
                slotInput.trim().isEmpty()) {

            return;
        }

        try {

            int slotId = Integer.parseInt(slotInput);

            try (
                    Connection conn =
                            DatabaseConnection.getConnection()
            ) {

                String checkQuery =
                        "SELECT status FROM slots WHERE id=?";

                PreparedStatement checkStmt =
                        conn.prepareStatement(checkQuery);

                checkStmt.setInt(1, slotId);

                ResultSet rs =
                        checkStmt.executeQuery();

                if (rs.next() &&
                        rs.getString("status")
                                .equalsIgnoreCase("available")) {

                    String insertQuery =
                            """
                            INSERT INTO vehicles
                            (license_plate, type, entry_time, slot_id)
                            VALUES (?, ?, NOW(), ?)
                            """;

                    PreparedStatement insertStmt =
                            conn.prepareStatement(insertQuery);

                    insertStmt.setString(1, licensePlate);

                    insertStmt.setString(2, vehicleType);

                    insertStmt.setInt(3, slotId);

                    insertStmt.executeUpdate();

                    String updateSlot =
                            """
                            UPDATE slots
                            SET status='occupied'
                            WHERE id=?
                            """;

                    PreparedStatement updateStmt =
                            conn.prepareStatement(updateSlot);

                    updateStmt.setInt(1, slotId);

                    updateStmt.executeUpdate();

                    JOptionPane.showMessageDialog(
                            this,
                            "Vehicle Entered Successfully!");
                }

                else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Slot not available.");
                }
            }

        } catch (Exception ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Error entering vehicle.");
        }
    }

    // ================= EXIT VEHICLE =================
    private void exitVehicle() {

        String licensePlate =
                JOptionPane.showInputDialog(
                        this,
                        "Enter License Plate:");

        if (licensePlate == null ||
                licensePlate.trim().isEmpty()) {

            return;
        }

        try (
                Connection conn =
                        DatabaseConnection.getConnection()
        ) {

            String findVehicleQuery =
                    """
                    SELECT id, slot_id
                    FROM vehicles
                    WHERE license_plate=? 
                    AND exit_time IS NULL
                    """;

            PreparedStatement pstmt =
                    conn.prepareStatement(findVehicleQuery);

            pstmt.setString(1, licensePlate);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                int vehicleId = rs.getInt("id");

                int slotId = rs.getInt("slot_id");

                // Update vehicle exit time
                String exitQuery =
                        """
                        UPDATE vehicles
                        SET exit_time=NOW()
                        WHERE id=?
                        """;

                PreparedStatement pstmt2 =
                        conn.prepareStatement(exitQuery);

                pstmt2.setInt(1, vehicleId);

                pstmt2.executeUpdate();

                // Free slot
                String updateSlot =
                        """
                        UPDATE slots
                        SET status='available'
                        WHERE id=?
                        """;

                PreparedStatement pstmt3 =
                        conn.prepareStatement(updateSlot);

                pstmt3.setInt(1, slotId);

                pstmt3.executeUpdate();

                JOptionPane.showMessageDialog(
                        this,
                        "Vehicle Exited Successfully!");
            }

            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Vehicle not found.");
            }

        } catch (Exception ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Error exiting vehicle.");
        }
    }

    // ================= LOGOUT =================
    private void logout() {

        new WelcomeScreen().setVisible(true);

        dispose();
    }
}