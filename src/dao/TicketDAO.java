package dao;

import config.DatabaseConnection;
import model.Ticket;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class TicketDAO {
    public List<Ticket> getAllTickets() {

    List<Ticket> tickets = new ArrayList<>();

    String sql = "SELECT * FROM tickets";

    try {
        Connection connection = DatabaseConnection.getConnection();

        PreparedStatement statement = connection.prepareStatement(sql);

        ResultSet result = statement.executeQuery();

        while (result.next()) {

            Ticket ticket = new Ticket();

            ticket.setId(result.getInt("id"));
            ticket.setTicketName(result.getString("ticket_name"));
            ticket.setPrice(result.getDouble("price"));
            ticket.setStock(result.getInt("stock"));

            tickets.add(ticket);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return tickets;
}
    public boolean addTicket(Ticket ticket) {

    String sql = "INSERT INTO tickets (ticket_name, price, stock) VALUES (?, ?, ?)";

    try {
        Connection connection = DatabaseConnection.getConnection();

        PreparedStatement statement = connection.prepareStatement(sql);

        statement.setString(1, ticket.getTicketName());
        statement.setDouble(2, ticket.getPrice());
        statement.setInt(3, ticket.getStock());

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }

}
    public boolean updateTicket(Ticket ticket) {

        String sql = "UPDATE tickets SET ticket_name = ?, price = ?, stock = ? WHERE id = ?";

        try {
            Connection connection = DatabaseConnection.getConnection();

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, ticket.getTicketName());
            statement.setDouble(2, ticket.getPrice());
            statement.setInt(3, ticket.getStock());
            statement.setInt(4, ticket.getId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }
    public boolean deleteTicket(int id) {

    String sql = "DELETE FROM tickets WHERE id = ?";

    try {
        Connection connection = DatabaseConnection.getConnection();

        PreparedStatement statement = connection.prepareStatement(sql);

        statement.setInt(1, id);

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }

}
    public Ticket getTicketById(int id) {

    String sql = "SELECT * FROM tickets WHERE id = ?";

    try {
        Connection connection = DatabaseConnection.getConnection();

        PreparedStatement statement = connection.prepareStatement(sql);

        statement.setInt(1, id);

        ResultSet result = statement.executeQuery();

        if (result.next()) {

            Ticket ticket = new Ticket();

            ticket.setId(result.getInt("id"));
            ticket.setTicketName(result.getString("ticket_name"));
            ticket.setPrice(result.getDouble("price"));
            ticket.setStock(result.getInt("stock"));

            return ticket;
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}
    
}