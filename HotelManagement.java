
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import model.Guest;
import service.HotelService;

public class HotelManagementGUI extends JFrame {

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtEmail;
    private JTextField txtRoomType;
    private JTextField txtDays;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnSearch;
    private JButton btnClear;

    private JTable guestTable;
    private DefaultTableModel tableModel;

    private HotelService hotelService;

    public HotelManagementGUI() {

        hotelService = new HotelService();

        setTitle("Hotel Management System");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(
            new BorderLayout(10, 10)
        );

        JLabel heading = new JLabel(
            "HOTEL MANAGEMENT SYSTEM",
            SwingConstants.CENTER
        );

        heading.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        mainPanel.add(heading, BorderLayout.NORTH);

        // Guest Information Form

        JPanel formPanel = new JPanel(
            new GridLayout(5, 2, 10, 15)
        );

        formPanel.setBorder(
            BorderFactory.createTitledBorder(
                "Guest Information"
            )
        );

        formPanel.add(new JLabel("Booking ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Guest Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Room Type:"));
        txtRoomType = new JTextField();
        formPanel.add(txtRoomType);

        formPanel.add(new JLabel("Number of Days:"));
        txtDays = new JTextField();
        formPanel.add(txtDays);

        // Table Columns

        String[] columns = {
            "Booking ID",
            "Guest Name",
            "Email",
            "Room Type",
            "Number of Days"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        guestTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(guestTable);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder(
                "Guest Records"
            )
        );

        // Center Panel

        JPanel centerPanel = new JPanel(
            new GridLayout(1, 2, 15, 15)
        );

        centerPanel.add(formPanel);
        centerPanel.add(scrollPane);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Button Panel

        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 5, 10, 10)
        );

        btnAdd = new JButton("Add Guest");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnSearch = new JButton("Search");
        btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Button Actions

        btnAdd.addActionListener(e -> addGuest());

        btnSearch.addActionListener(e -> searchGuest());

        btnUpdate.addActionListener(e -> updateGuest());

        btnDelete.addActionListener(e -> deleteGuest());

        btnClear.addActionListener(e -> clearFields());

        guestTable.getSelectionModel()
            .addListSelectionListener(e -> {

                if (!e.getValueIsAdjusting()) {
                    loadSelectedGuest();
                }
            });

        setVisible(true);
    }

    // Add Guest

    private void addGuest() {

        if (!validateFields()) {
            return;
        }

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String roomType = txtRoomType.getText().trim();

        int days = Integer.parseInt(
            txtDays.getText().trim()
        );

        Guest guest = new Guest(
            id, name, email, roomType, days
        );

        boolean added = hotelService.addGuest(guest);

        if (added) {

            refreshTable();

            JOptionPane.showMessageDialog(
                this,
                "Guest added successfully!"
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Booking ID already exists!"
            );
        }
    }

    // Search Guest

    private void searchGuest() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter Booking ID."
            );

            return;
        }

        Guest guest = hotelService.searchGuest(id);

        if (guest != null) {

            txtName.setText(guest.getName());

            txtEmail.setText(guest.getEmail());

            txtRoomType.setText(guest.getRoomType());

            txtDays.setText(
                String.valueOf(guest.getNumberOfDays())
            );

            JOptionPane.showMessageDialog(
                this,
                "Guest found successfully!"
            );

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Guest not found!"
            );
        }
    }

    // Update Guest

    private void updateGuest() {

        if (!validateFields()) {
            return;
        }

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String roomType = txtRoomType.getText().trim();

        int days = Integer.parseInt(
            txtDays.getText().trim()
        );

        boolean updated = hotelService.updateGuest(
            id, name, email, roomType, days
        );

        if (updated) {

            refreshTable();

            JOptionPane.showMessageDialog(
                this,
                "Guest updated successfully!"
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Guest not found!"
            );
        }
    }

    // Delete Guest

    private void deleteGuest() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter Booking ID."
            );

            return;
        }

        Guest guest = hotelService.searchGuest(id);

        if (guest == null) {

            JOptionPane.showMessageDialog(
                this,
                "Guest not found!"
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this guest?",
            "Delete Confirmation",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            hotelService.deleteGuest(id);

            refreshTable();

            JOptionPane.showMessageDialog(
                this,
                "Guest deleted successfully!"
            );

            clearFields();
        }
    }

   
    private void clearFields() {

        txtId.setText("");
        txtName.setText("");
        txtEmail.setText("");
        txtRoomType.setText("");
        txtDays.setText("");

        guestTable.clearSelection();
    }

 
    private boolean validateFields() {

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String roomType = txtRoomType.getText().trim();
        String daysText = txtDays.getText().trim();

        if (id.isEmpty() || name.isEmpty() ||
            email.isEmpty() || roomType.isEmpty() ||
            daysText.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please fill in all fields."
            );

            return false;
        }

        try {

            int days = Integer.parseInt(daysText);

            if (days <= 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "Number of Days must be greater than 0."
                );

                return false;
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid Number of Days."
            );

            return false;
        }

        return true;
    }

    // Refresh Table

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Guest g : hotelService.getAllGuests()) {

            Object[] row = {
                g.getBookingId(),
                g.getName(),
                g.getEmail(),
                g.getRoomType(),
                g.getNumberOfDays()
            };

            tableModel.addRow(row);
        }
    }

    // Load Selected Guest

    private void loadSelectedGuest() {

        int selectedRow = guestTable.getSelectedRow();

        if (selectedRow >= 0) {

            txtId.setText(
                tableModel.getValueAt(selectedRow, 0).toString()
            );

            txtName.setText(
                tableModel.getValueAt(selectedRow, 1).toString()
            );

            txtEmail.setText(
                tableModel.getValueAt(selectedRow, 2).toString()
            );

            txtRoomType.setText(
                tableModel.getValueAt(selectedRow, 3).toString()
            );

            txtDays.setText(
                tableModel.getValueAt(selectedRow, 4).toString()
            );
        }
    }
}
