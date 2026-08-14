package school.hei.blocnotes.repository;

import org.springframework.stereotype.Repository;
import school.hei.blocnotes.model.User;
import school.hei.blocnotes.model.UserStatus;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    public List<User> findAll() {

        List<User> users = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/blocnotes",
                "postgres",
                "4268EndrikaP*");
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT * FROM \"user\"")) {


            while (resultSet.next()) {
                User user = new User(
                        resultSet.getString("id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("user_name"),
                        resultSet.getString("email"),
                        UserStatus.valueOf(resultSet.getString("status")),
                        new ArrayList<>()
                );
                users.add(user);
            }
        } catch (SQLException e) {
            System.out.println("Database error : " + e.getMessage());
        }

        return users;
    }
}