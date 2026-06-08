import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ProductFrame extends JFrame {
    private JTextField idField;
    private JTextField nameField;
    private JTextField categoryField;
    private JTextField priceField;
    private JTextField quantityField;
    private JTextField searchField;

    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;
    private JButton searchButton;
    private JButton backButton;

    private JTable productTable;
    private DefaultTableModel tableModel;

    public ProductFrame() {
        setTitle("Inventory Management System - Products");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel titleLabel = new JLabel("Product Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBounds(300, 20, 300, 30);
        add(titleLabel);

        JLabel idLabel = new JLabel("Product ID:");
        idLabel.setBounds(50, 80, 100, 25);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(160, 80, 200, 25);
        idField.setEditable(false);
        add(idField);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 120, 100, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(160, 120, 200, 25);
        add(nameField);

        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setBounds(50, 160, 100, 25);
        add(categoryLabel);

        categoryField = new JTextField();
        categoryField.setBounds(160, 160, 200, 25);
        add(categoryField);

        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setBounds(50, 200, 100, 25);
        add(priceLabel);

        priceField = new JTextField();
        priceField.setBounds(160, 200, 200, 25);
        add(priceField);

        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setBounds(50, 240, 100, 25);
        add(quantityLabel);

        quantityField = new JTextField();
        quantityField.setBounds(160, 240, 200, 25);
        add(quantityField);

        addButton = new JButton("Add");
        addButton.setBounds(50, 300, 90, 30);
        add(addButton);

        updateButton = new JButton("Update");
        updateButton.setBounds(150, 300, 90, 30);
        add(updateButton);

        deleteButton = new JButton("Delete");
        deleteButton.setBounds(250, 300, 90, 30);
        add(deleteButton);

        clearButton = new JButton("Clear");
        clearButton.setBounds(350, 300, 90, 30);
        add(clearButton);

        backButton = new JButton("Back");
        backButton.setBounds(450, 300, 90, 30);
        add(backButton);

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setBounds(430, 80, 80, 25);
        add(searchLabel);

        searchField = new JTextField();
        searchField.setBounds(500, 80, 200, 25);
        add(searchField);

        searchButton = new JButton("Search");
        searchButton.setBounds(710, 80, 90, 25);
        add(searchButton);

        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(new String[]{"ID", "Name", "Category", "Price", "Quantity"});

        productTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(productTable);
        scrollPane.setBounds(430, 120, 370, 350);
        add(scrollPane);

        addButton.addActionListener(e -> addProduct());
        updateButton.addActionListener(e -> updateProduct());
        deleteButton.addActionListener(e -> deleteProduct());
        clearButton.addActionListener(e -> clearFields());
        searchButton.addActionListener(e -> searchProduct());
        backButton.addActionListener(e -> {
            new DashboardFrame().setVisible(true);
            dispose();
        });

        productTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = productTable.getSelectedRow();

                idField.setText(tableModel.getValueAt(selectedRow, 0).toString());
                nameField.setText(tableModel.getValueAt(selectedRow, 1).toString());
                categoryField.setText(tableModel.getValueAt(selectedRow, 2).toString());
                priceField.setText(tableModel.getValueAt(selectedRow, 3).toString());
                quantityField.setText(tableModel.getValueAt(selectedRow, 4).toString());
            }
        });

        loadProducts();
    }

    private void addProduct() {
        String name = nameField.getText();
        String category = categoryField.getText();
        String priceText = priceField.getText();
        String quantityText = quantityField.getText();

        if (name.isEmpty() || category.isEmpty() || priceText.isEmpty() || quantityText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try {
            double price = Double.parseDouble(priceText);
            int quantity = Integer.parseInt(quantityText);

            Connection connection = DBConnection.getConnection();

            String sql = "INSERT INTO products (product_name, category, price, quantity) VALUES (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, name);
            statement.setString(2, category);
            statement.setDouble(3, price);
            statement.setInt(4, quantity);

            statement.executeUpdate();

            JOptionPane.showMessageDialog(this, "Product Added Successfully!");

            connection.close();
            clearFields();
            loadProducts();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Price must be number and Quantity must be integer!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Product Add Failed!");
            e.printStackTrace();
        }
    }

    private void loadProducts() {
        tableModel.setRowCount(0);

        try {
            Connection connection = DBConnection.getConnection();

            String sql = "SELECT * FROM products";
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                tableModel.addRow(new Object[]{
                        resultSet.getInt("id"),
                        resultSet.getString("product_name"),
                        resultSet.getString("category"),
                        resultSet.getDouble("price"),
                        resultSet.getInt("quantity")
                });
            }

            connection.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Product Load Failed!");
            e.printStackTrace();
        }
    }

    private void updateProduct() {
        String id = idField.getText();
        String name = nameField.getText();
        String category = categoryField.getText();
        String priceText = priceField.getText();
        String quantityText = quantityField.getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a product from table!");
            return;
        }

        if (name.isEmpty() || category.isEmpty() || priceText.isEmpty() || quantityText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try {
            double price = Double.parseDouble(priceText);
            int quantity = Integer.parseInt(quantityText);

            Connection connection = DBConnection.getConnection();

            String sql = "UPDATE products SET product_name=?, category=?, price=?, quantity=? WHERE id=?";
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, name);
            statement.setString(2, category);
            statement.setDouble(3, price);
            statement.setInt(4, quantity);
            statement.setInt(5, Integer.parseInt(id));

            statement.executeUpdate();

            JOptionPane.showMessageDialog(this, "Product Updated Successfully!");

            connection.close();
            clearFields();
            loadProducts();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Price must be number and Quantity must be integer!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Product Update Failed!");
            e.printStackTrace();
        }
    }

    private void deleteProduct() {
        String id = idField.getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a product from table!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this product?");

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Connection connection = DBConnection.getConnection();

                String sql = "DELETE FROM products WHERE id=?";
                PreparedStatement statement = connection.prepareStatement(sql);

                statement.setInt(1, Integer.parseInt(id));
                statement.executeUpdate();

                JOptionPane.showMessageDialog(this, "Product Deleted Successfully!");

                connection.close();
                clearFields();
                loadProducts();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Product Delete Failed!");
                e.printStackTrace();
            }
        }
    }

    private void searchProduct() {
        String searchText = searchField.getText();

        tableModel.setRowCount(0);

        try {
            Connection connection = DBConnection.getConnection();

            String sql = "SELECT * FROM products WHERE product_name LIKE ? OR category LIKE ?";
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, "%" + searchText + "%");
            statement.setString(2, "%" + searchText + "%");

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                tableModel.addRow(new Object[]{
                        resultSet.getInt("id"),
                        resultSet.getString("product_name"),
                        resultSet.getString("category"),
                        resultSet.getDouble("price"),
                        resultSet.getInt("quantity")
                });
            }

            connection.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Search Failed!");
            e.printStackTrace();
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        categoryField.setText("");
        priceField.setText("");
        quantityField.setText("");
        searchField.setText("");
        loadProducts();
    }
}