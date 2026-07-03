package model;

public class Ticket {

    private int id;
    private String ticketName;
    private double price;
    private int stock;

    public Ticket() {
    }

    public Ticket(int id, String ticketName, double price, int stock) {
        this.id = id;
        this.ticketName = ticketName;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTicketName() {
        return ticketName;
    }

    public void setTicketName(String ticketName) {
        this.ticketName = ticketName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        java.text.NumberFormat formatNumber = java.text.NumberFormat.getNumberInstance(new java.util.Locale("id", "ID"));
        return ticketName + " - Rp " + formatNumber.format(price);
    }

}