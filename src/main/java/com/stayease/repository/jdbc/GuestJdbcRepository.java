package com.stayease.repository.jdbc;

import com.stayease.config.DatabaseConfig;
import com.stayease.exception.DatabaseException;
import com.stayease.model.entity.GuestEntity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GuestJdbcRepository {

    public boolean existsByEmail(String email) {

        String sql = """
            SELECT * FROM customers
            WHERE email = ?
            """;

        try (
                Connection connection =
                        DatabaseConfig.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)
        ) {

            preparedStatement.setString(1, email);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            return resultSet.next();

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed To Check Email"
            );
        }
    }

    public void deleteGuest(Long guestId) {

        String sql = """
            DELETE FROM customers
            WHERE customer_id = ?
            """;

        try (
                Connection connection =
                        DatabaseConfig.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)
        ) {

            preparedStatement.setLong(
                    1,
                    guestId
            );

            int rowsAffected =
                    preparedStatement.executeUpdate();

            if (rowsAffected > 0) {

                System.out.println(
                        "Guest Deleted Successfully"
                );

            } else {

                System.out.println(
                        "Guest Not Found"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Failed To Delete Guest"
            );

            e.printStackTrace();
        }
    }


    public void updateGuestPhone(
            Long guestId,
            String newPhone
    ) {

        String sql = """
            UPDATE customers
            SET phone = ?
            WHERE customer_id = ?
            """;

        try (
                Connection connection =
                        DatabaseConfig.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)
        ) {

            preparedStatement.setString(
                    1,
                    newPhone
            );

            preparedStatement.setLong(
                    2,
                    guestId
            );

            int rowsAffected =
                    preparedStatement.executeUpdate();

            if (rowsAffected > 0) {

                System.out.println(
                        "Guest Updated Successfully"
                );

            } else {

                System.out.println(
                        "Guest Not Found"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Failed To Update Guest"
            );

            e.printStackTrace();
        }
    }

    public GuestEntity findGuestByEmail(String email) {

        String sql = """
            SELECT * FROM customers
            WHERE email = ?
            """;

        try (
                Connection connection =
                        DatabaseConfig.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)
        ) {

            preparedStatement.setString(1, email);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {

                GuestEntity guest =
                        new GuestEntity();

                guest.setGuestId(
                        resultSet.getLong("customer_id")
                );

                guest.setFullName(
                        resultSet.getString("full_name")
                );

                guest.setEmail(
                        resultSet.getString("email")
                );

                guest.setPhone(
                        resultSet.getString("phone")
                );

                guest.setPasswordHash(
                        resultSet.getString("password_hash")
                );

                return guest;
            }

        } catch (SQLException e) {

            System.out.println(
                    "Failed To Find Guest"
            );

            e.printStackTrace();
        }

        return null;
    }

    public void getAllGuests() {

        String sql = """
            SELECT * FROM customers
            """;

        try (
                Connection connection =
                        DatabaseConfig.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);

                ResultSet resultSet =
                        preparedStatement.executeQuery()
        ) {

            while (resultSet.next()) {

                GuestEntity guest = new GuestEntity();

                guest.setGuestId(
                        resultSet.getLong("customer_id")
                );

                guest.setFullName(
                        resultSet.getString("full_name")
                );

                guest.setEmail(
                        resultSet.getString("email")
                );

                guest.setPhone(
                        resultSet.getString("phone")
                );

                guest.setPasswordHash(
                        resultSet.getString("password_hash")
                );

                System.out.println(
                        guest.getGuestId()
                                + " | "
                                + guest.getFullName()
                                + " | "
                                + guest.getEmail()
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Failed To Fetch Guests"
            );

            e.printStackTrace();
        }
    }

    public void saveGuest(GuestEntity guest) {

        String sql = """
                INSERT INTO customers
                (full_name, email, phone, password_hash)
                VALUES (?, ?, ?, ?)
                """;

        try (
                Connection connection =
                        DatabaseConfig.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)
        ) {

            preparedStatement.setString(
                    1,
                    guest.getFullName()
            );

            preparedStatement.setString(
                    2,
                    guest.getEmail()
            );

            preparedStatement.setString(
                    3,
                    guest.getPhone()
            );

            preparedStatement.setString(
                    4,
                    guest.getPasswordHash()
            );

            preparedStatement.executeUpdate();

            System.out.println(
                    "Guest Saved Successfully"
            );

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed To Save Guest"
            );
        }
    }
}