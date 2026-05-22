package com.stayease.service;

import com.stayease.exception.InvalidGuestException;
import com.stayease.model.entity.RoomEntity;
import com.stayease.model.enums.RoomStatus;
import com.stayease.repository.jdbc.RoomJdbcRepository;

public class RoomService {

    public void changeRoomStatus(
            String roomNumber,
            RoomStatus roomStatus
    ) {

        if (roomNumber == null || roomNumber.isBlank()) {
            throw new InvalidGuestException(
                    "Room Number Cannot Be Empty"
            );
        }

        repository.updateRoomStatus(
                roomNumber,
                roomStatus
        );
    }

    private final RoomJdbcRepository repository =
            new RoomJdbcRepository();

    public void addRoom(RoomEntity room) {

        if (room.getRoomNumber() == null
                || room.getRoomNumber().isBlank()) {

            throw new InvalidGuestException(
                    "Room Number Cannot Be Empty"
            );
        }

        if (room.getPricePerNight() == null
                || room.getPricePerNight().doubleValue() <= 0) {

            throw new InvalidGuestException(
                    "Room Price Must Be Greater Than Zero"
            );
        }

      //  repository.saveRoom(room);
        if (repository.existsByRoomNumber(room.getRoomNumber())) {

            throw new InvalidGuestException(
                    "Room Number Already Exists"
            );
        }

        System.out.println("Room Added Successfully");
    }

    public void viewAllRooms() {

        repository.getAllRooms();
    }
}