package view;

import dao.TransactionDAO;
import dao.TicketDAO;

import model.Ticket;
import model.Transaction;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;


public class TransactionPanel extends JPanel {

    private JLabel ticketLabel;
    private JLabel buyerLabel;
    private JLabel quantityLabel;

    private JComboBox<Ticket> ticketComboBox;

    private JTextField buyerField;
    private JTextField quantityField;

    private JButton buyButton;

    private TicketDAO ticketDAO;
    private TransactionDAO transactionDAO;

    public TransactionPanel() {

        ticketDAO = new TicketDAO();

        transactionDAO = new TransactionDAO();

        initializeComponents();

        initializePanel();

        loadTickets();

    }

    private void loadTickets() {

        ticketComboBox.removeAllItems();

        for (Ticket ticket : ticketDAO.getAllTickets()) {

            if (ticket.getStock() > 0) {
                ticketComboBox.addItem(ticket);
            }

        }

    }

    private void buyTicket() {

        Ticket selectedTicket = (Ticket) ticketComboBox.getSelectedItem();

        if (selectedTicket == null) {
            JOptionPane.showMessageDialog(this, "Silakan pilih tiket.");
            return;
        }

        String buyerName = buyerField.getText().trim();

        String quantityText = quantityField.getText().trim();

        if (buyerName.isEmpty() || quantityText.isEmpty()) {

            JOptionPane.showMessageDialog(this, "Semua field harus diisi.");

            return;
        }

        try {

            int quantity = Integer.parseInt(quantityText);
            if (quantity <= 0) {

                JOptionPane.showMessageDialog(this, "Jumlah pembelian minimal 1.");

                return;
            }

            if (!transactionDAO.checkStock(selectedTicket.getId(), quantity)) {

                JOptionPane.showMessageDialog(this, "Stok tiket tidak mencukupi.");

                return;

            }

            double totalPrice = selectedTicket.getPrice() * quantity;

            Transaction transaction = new Transaction();

            transaction.setTicketId(selectedTicket.getId());

            transaction.setBuyerName(buyerName);

            transaction.setQuantity(quantity);

            transaction.setTotalPrice(totalPrice);

            boolean success = transactionDAO.addTransaction(transaction);

            if (success) {

                transactionDAO.updateStock(selectedTicket.getId(), quantity);
                java.text.NumberFormat formatNumber = java.text.NumberFormat.getNumberInstance(new java.util.Locale("id", "ID"));
                JOptionPane.showMessageDialog(
                        this,
                        "Transaksi berhasil.\nTotal pembayaran : Rp " + formatNumber.format(totalPrice)
                );

                resetForm();

                loadTickets();

            } else {

                JOptionPane.showMessageDialog(this, "Transaksi gagal.");

            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "Jumlah harus berupa angka.");

        }

    }

    private void resetForm() {

        buyerField.setText("");

        quantityField.setText("");

        if (ticketComboBox.getItemCount() > 0) {
            ticketComboBox.setSelectedIndex(0);
        }

        buyerField.requestFocus();

    }

    private void initializeComponents() {

        ticketLabel = new JLabel("Pilih Tiket");

        buyerLabel = new JLabel("Nama Pembeli");

        quantityLabel = new JLabel("Jumlah");

        ticketComboBox = new JComboBox<>();

        buyerField = new JTextField();

        quantityField = new JTextField();

        buyButton = new JButton("Beli Tiket");

        buyButton.addActionListener(e -> buyTicket());

    }

    private void initializePanel() {

        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        formPanel.add(ticketLabel);
        formPanel.add(ticketComboBox);

        formPanel.add(buyerLabel);
        formPanel.add(buyerField);

        formPanel.add(quantityLabel);
        formPanel.add(quantityField);

        formPanel.add(new JLabel());

        formPanel.add(buyButton);

        add(formPanel, BorderLayout.NORTH);

    }

}