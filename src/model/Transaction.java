package model;

import java.sql.Timestamp;

public class Transaction {

    private int id;
    private int ticketId;
    private String buyerName;
    private int quantity;
    private double totalPrice;
    private Timestamp transactionDate;

    public Transaction() {
    }

    public Transaction(int id, int ticketId, String buyerName, int quantity, double totalPrice,
            Timestamp transactionDate) {
        this.id = id;
        this.ticketId = ticketId;
        this.buyerName = buyerName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.transactionDate = transactionDate;
    }

    public int getId() {
        return id;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Timestamp getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Timestamp transactionDate) {
        this.transactionDate = transactionDate;
    }

}