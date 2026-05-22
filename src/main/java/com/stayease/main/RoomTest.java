package com.stayease.main;

import com.stayease.exception.GlobalExceptionHandler;
import com.stayease.model.entity.RoomEntity;
import com.stayease.model.enums.RoomStatus;
import com.stayease.model.enums.RoomType;
import com.stayease.service.RoomService;

import java.math.BigDecimal;

public class RoomTest {

    public static void main(String[] args) {

        try {
            RoomEntity room = new RoomEntity();

            room.setRoomNumber("102");
            room.setRoomType(RoomType.STANDARD);
            room.setPricePerNight(new BigDecimal("1500.00"));
            room.setRoomStatus(RoomStatus.AVAILABLE);

            RoomService service = new RoomService();

            service.changeRoomStatus(
                    "102",
                    RoomStatus.MAINTENANCE
            );

        } catch (Exception e) {

            GlobalExceptionHandler.handle(e);
        }
    }
}