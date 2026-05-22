package com.stayease.main;

import com.stayease.exception.GlobalExceptionHandler;
import com.stayease.model.entity.GuestEntity;
import com.stayease.service.GuestService;

public class GuestTest {

    public static void main(String[] args) {

        try {
            GuestEntity guest = new GuestEntity();

            guest.setFullName("Mahendra");
            guest.setEmail("mahendra2@gmail.com");
            guest.setPhone("9876543210");
            guest.setPasswordHash("12345");

            GuestService service = new GuestService();

            service.registerGuest(guest);

        } catch (Exception e) {

            GlobalExceptionHandler.handle(e);
        }
    }
}