package com.stayease.repository.jdbc;

import com.stayease.config.DatabaseConfig;
import com.stayease.exception.DatabaseException;
import com.stayease.model.entity.RoomEntity;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.stayease.model.enums.RoomStatus;
import com.stayease.model.enums.RoomType;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RoomJdbcRepository {

    public void updateRoomStatusById(
            Long roomId,
            RoomStatus roomStatus
    ) {

        String sql = """
            UPDATE rooms
            SET room_status = ?
            WHERE room_id = ?
            """;

        try (
                Connection connection =
                        DatabaseConfig.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)
        ) {

            preparedStatement.setString(
                    1,
                    roomStatus.name()
            );

            preparedStatement.setLong(
                    2,
                    roomId
            );

            int rowsAffected =
                    preparedStatement.executeUpdate();

            if (rowsAffected == 0) {

                throw new DatabaseException(
                        "Room Not Found"
                );
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed To Update Room Status"
            );
        }
    }

    public RoomStatus getRoomStatusById(Long roomId) {

        String sql = """
            SELECT room_status
            FROM rooms
            WHERE room_id = ?
            """;

        try (
                Connection connection =
                        DatabaseConfig.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)
        ) {

            preparedStatement.setLong(1, roomId);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {
                return RoomStatus.valueOf(
                        resultSet.getString("room_status")
                );
            }

            throw new DatabaseException("Room Not Found");

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed To Check Room Status"
            );
        }
    }
    public void updateRoomStatus(
            String roomNumber,
            RoomStatus roomStatus
    ) {

        String sql = """
            UPDATE rooms
            SET room_status = ?
            WHERE room_number = ?
            """;

        try (
                Connection connection =
                        DatabaseConfig.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)
        ) {

            preparedStatement.setString(
                    1,
                    roomStatus.name()
            );

            preparedStatement.setString(
                    2,
                    roomNumber
            );

            int rowsAffected =
                    preparedStatement.executeUpdate();

            if (rowsAffected == 0) {
                throw new DatabaseException(
                        "Room Not Found"
                );
            }

            System.out.println(
                    "Room Status Updated Successfully"
            );

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed To Update Room Status"
            );
        }
    }

    public boolean existsByRoomNumber(String roomNumber) {

        String sql = """
            SELECT * FROM rooms
            WHERE room_number = ?
            """;

        try (
                Connection connection =
                        DatabaseConfig.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)
        ) {

            preparedStatement.setString(1, roomNumber);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            return resultSet.next();

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed To Check Room Number"
            );
        }
    }

    public void getAllRooms() {

        String sql = """
            SELECT * FROM rooms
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

                RoomEntity room =
                        new RoomEntity();

                room.setRoomId(
                        resultSet.getLong("room_id")
                );

                room.setRoomNumber(
                        resultSet.getString("room_number")
                );

                room.setRoomType(
                        RoomType.valueOf(
                                resultSet.getString("room_type")
                        )
                );

                room.setPricePerNight(
                        resultSet.getBigDecimal(
                                "price_per_night"
                        )
                );

                room.setRoomStatus(
                        RoomStatus.valueOf(
                                resultSet.getString("room_status")
                        )
                );

                System.out.println(
                        room.getRoomNumber()
                                + " | "
                                + room.getRoomType()
                                + " | "
                                + room.getPricePerNight()
                );
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed To Fetch Rooms"
            );
        }
    }

    public void saveRoom(RoomEntity room) {

        String sql = """
                INSERT INTO rooms
                (room_number, room_type, price_per_night, room_status)
                VALUES (?, ?, ?, ?)
                """;

        try (
                Connection connection =
                        DatabaseConfig.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)
        ) {

            preparedStatement.setString(1, room.getRoomNumber());
            preparedStatement.setString(2, room.getRoomType().name());
            preparedStatement.setBigDecimal(3, room.getPricePerNight());
            preparedStatement.setString(4, room.getRoomStatus().name());

            preparedStatement.executeUpdate();

            System.out.println("Room Saved Successfully");

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed To Save Room"
            );
        }
    }
}