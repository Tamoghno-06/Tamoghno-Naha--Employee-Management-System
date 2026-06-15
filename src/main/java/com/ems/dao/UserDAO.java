package com.ems.dao;

import com.ems.model.User;
import com.ems.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class UserDAO {

    public Optional<User> authenticate(String username, String password) throws SQLException {
        String sql = "SELECT id, username, role, employee_id FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }

                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setRole(rs.getString("role"));
                int employeeId = rs.getInt("employee_id");
                if (!rs.wasNull()) {
                    user.setEmployeeId(employeeId);
                }
                return Optional.of(user);
            }
        }
    }
}
