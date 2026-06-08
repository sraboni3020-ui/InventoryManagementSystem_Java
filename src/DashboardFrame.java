import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {
    private JButton productButton;
    private JButton logoutButton;

    public DashboardFrame() {
        setTitle("Inventory Management System - Dashboard");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel titleLabel = new JLabel("Inventory Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setBounds(60, 40, 350, 30);
        add(titleLabel);

        productButton = new JButton("Manage Products");
        productButton.setBounds(130, 110, 180, 40);
        add(productButton);

        logoutButton = new JButton("Logout");
        logoutButton.setBounds(130, 170, 180, 40);
        add(logoutButton);

        productButton.addActionListener(e -> {
            new ProductFrame().setVisible(true);
            dispose();
        });

        logoutButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }
}