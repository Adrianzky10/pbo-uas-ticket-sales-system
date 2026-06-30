package dao;

import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

  public boolean login(String username, String password) {

    String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

    try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, username);
        statement.setString(2, password);

        try (ResultSet result = statement.executeQuery()) {
            return result.next();
        }

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }

}
}