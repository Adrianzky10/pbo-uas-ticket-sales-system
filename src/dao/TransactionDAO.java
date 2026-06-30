package dao;

import config.DatabaseConnection;
import model.Transaction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionDAO {

    public boolean checkStock(int ticketId, int quantity) {

    String sql = "SELECT stock FROM tickets WHERE id = ?";

    try {
        Connection connection = DatabaseConnection.getConnection();

        PreparedStatement statement = connection.prepareStatement(sql);

        statement.setInt(1, ticketId);

        ResultSet result = statement.executeQuery();

        if (result.next()) {
            int stock = result.getInt("stock");
            return stock >= quantity;
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}
    public boolean updateStock(int ticketId, int quantity) {

    String sql = "UPDATE tickets SET stock = stock - ? WHERE id = ?";

    try {
        Connection connection = DatabaseConnection.getConnection();

        PreparedStatement statement = connection.prepareStatement(sql);

        statement.setInt(1, quantity);
        statement.setInt(2, ticketId);

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }

}
    public boolean addTransaction(Transaction transaction) {

    String sql = "INSERT INTO transactions (ticket_id, buyer_name, quantity, total_price) VALUES (?, ?, ?, ?)";

    try {
        Connection connection = DatabaseConnection.getConnection();

        PreparedStatement statement = connection.prepareStatement(sql);

        statement.setInt(1, transaction.getTicketId());
        statement.setString(2, transaction.getBuyerName());
        statement.setInt(3, transaction.getQuantity());
        statement.setDouble(4, transaction.getTotalPrice());

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }

}
}