package view;

import model.Ticket;
import java.util.List;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import dao.TicketDAO;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import javax.swing.table.DefaultTableModel;

public class TicketPanel extends JPanel {
    private JLabel nameLabel;
    private JLabel priceLabel;
    private JLabel stockLabel;

    private JTextField nameField;
    private JTextField priceField;
    private JTextField stockField;

    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton resetButton;

    private JTable table;
    private DefaultTableModel tableModel;

    private TicketDAO ticketDAO;

    private int selectedId = -1;
    
    public TicketPanel() {

        ticketDAO = new TicketDAO();

        initializeComponents();

        initializePanel();

        loadTable();

    }

    private void initializeComponents() {

        nameLabel = new JLabel("Nama Tiket");

        priceLabel = new JLabel("Harga");

        stockLabel = new JLabel("Stok");

        nameField = new JTextField();

        priceField = new JTextField();

        stockField = new JTextField();

        addButton = new JButton("Tambah");

        updateButton = new JButton("Ubah");

        deleteButton = new JButton("Hapus");

        resetButton = new JButton("Reset");

        addButton.addActionListener(e -> addTicket());

        updateButton.addActionListener(e -> updateTicket());

        deleteButton.addActionListener(e -> deleteTicket());

        resetButton.addActionListener(e -> resetForm());

        tableModel = new DefaultTableModel();

        tableModel = new DefaultTableModel(
            new Object[]{"ID", "Nama", "Harga", "Stok"},
            0
        ) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

        };

        table = new JTable(tableModel);

        table.setRowHeight(28);

        table.getColumnModel().getColumn(0).setPreferredWidth(40);

        table.getColumnModel().getColumn(2).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            java.text.NumberFormat formatter = java.text.NumberFormat.getNumberInstance(new java.util.Locale("id", "ID"));
            @Override
            protected void setValue(Object value) {
                if (value instanceof Number) {
                    value = formatter.format(value);
                }
                super.setValue(value);
            }
        });

        table.addMouseListener(new MouseAdapter() {

        @Override
        public void mouseClicked(MouseEvent e) {
            selectTicket();
        }

});

    }

    private void initializePanel() {

        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        formPanel.add(nameLabel);
        formPanel.add(nameField);

        formPanel.add(priceLabel);
        formPanel.add(priceField);

        formPanel.add(stockLabel);
        formPanel.add(stockField);

        JPanel buttonPanel = new JPanel(new FlowLayout());

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(resetButton);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(formPanel, BorderLayout.CENTER);

        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        add(new JScrollPane(table), BorderLayout.CENTER);

    }

    private void loadTable() {

        tableModel.setRowCount(0);

        List<Ticket> tickets = ticketDAO.getAllTickets();

        for (Ticket ticket : tickets) {

            tableModel.addRow(new Object[]{
                    ticket.getId(),
                    ticket.getTicketName(),
                    ticket.getPrice(),
                    ticket.getStock()
            });

        }

    }

    private void addTicket() {

        String ticketName = nameField.getText().trim();

        String priceText = priceField.getText().trim();

        String stockText = stockField.getText().trim();

        if (ticketName.isEmpty() || priceText.isEmpty() || stockText.isEmpty()) {

            JOptionPane.showMessageDialog(this, "Semua field harus diisi!");

            return;
        }

        try {

            String cleanPriceText = priceText.replace(".", "").replace(",", "");
            double price = Double.parseDouble(cleanPriceText);
            int stock = Integer.parseInt(stockText);

            if (price <= 0) {
                JOptionPane.showMessageDialog(this, "Harga harus lebih dari 0.");
                return;
            }

            if (stock < 0) {
                JOptionPane.showMessageDialog(this, "Stok tidak boleh negatif.");
                return;
            }

            Ticket ticket = new Ticket();

            ticket.setTicketName(ticketName);
            ticket.setPrice(price);
            ticket.setStock(stock);

            boolean success = ticketDAO.addTicket(ticket);

            if (success) {

                JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan.");

                loadTable();

                resetForm();

            } else {

                JOptionPane.showMessageDialog(this, "Gagal menambahkan data.");

            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "Harga dan stok harus berupa angka.");

        }

    }

    private void resetForm() {

        selectedId = -1;

        nameField.setText("");

        priceField.setText("");

        stockField.setText("");

        table.clearSelection();

        nameField.requestFocus();

    }


    private void updateTicket() {

        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin diubah.");
            return;
        }

        String ticketName = nameField.getText().trim();
        String priceText = priceField.getText().trim();
        String stockText = stockField.getText().trim();

        if (ticketName.isEmpty() || priceText.isEmpty() || stockText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field harus diisi.");
            return;
        }

        try {

            String cleanPriceText = priceText.replace(".", "").replace(",", "");
            double price = Double.parseDouble(cleanPriceText);
            int stock = Integer.parseInt(stockText);

            if (price <= 0) {
                JOptionPane.showMessageDialog(this, "Harga harus lebih dari 0.");
                return;
            }

            if (stock < 0) {
                JOptionPane.showMessageDialog(this, "Stok tidak boleh negatif.");
                return;
            }

            Ticket ticket = new Ticket();

            ticket.setId(selectedId);
            ticket.setTicketName(ticketName);
            ticket.setPrice(price);
            ticket.setStock(stock);

            boolean success = ticketDAO.updateTicket(ticket);

            if (success) {

                JOptionPane.showMessageDialog(this, "Data berhasil diubah.");

                loadTable();

                resetForm();

            } else {

                JOptionPane.showMessageDialog(this, "Data gagal diubah.");

            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "Harga dan stok harus berupa angka.");

        }

    }

    private void deleteTicket() {

        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Apakah Anda yakin ingin menghapus data ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            boolean success = ticketDAO.deleteTicket(selectedId);

            if (success) {

                JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");

                loadTable();

                resetForm();

            } else {

                JOptionPane.showMessageDialog(this, "Data gagal dihapus.");

            }

        }

    }

    private void selectTicket() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            return;
        }

        selectedId = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());

        nameField.setText(tableModel.getValueAt(selectedRow, 1).toString());

        Object priceObj = tableModel.getValueAt(selectedRow, 2);
        if (priceObj instanceof Double) {
            double p = (Double) priceObj;
            if (p == (long) p) {
                java.text.NumberFormat formatter = java.text.NumberFormat.getNumberInstance(new java.util.Locale("id", "ID"));
                priceField.setText(formatter.format(p));
            } else {
                priceField.setText(String.valueOf(p));
            }
        } else {
            priceField.setText(priceObj.toString());
        }

        stockField.setText(tableModel.getValueAt(selectedRow, 3).toString());

    }


}