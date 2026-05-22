package com.stayease.service;

import com.stayease.exception.InvalidGuestException;
import com.stayease.model.entity.GuestEntity;
import com.stayease.repository.jdbc.GuestJdbcRepository;
import com.stayease.util.ValidationUtil;

public class GuestService {

    private final GuestJdbcRepository repository =
            new GuestJdbcRepository();

    public void registerGuest(GuestEntity guest) {

        if (!ValidationUtil.isValidName(guest.getFullName())) {
            throw new InvalidGuestException(
                    "Guest Name Cannot Be Empty"
            );
        }

        if (!ValidationUtil.isValidEmail(guest.getEmail())) {
            throw new InvalidGuestException(
                    "Invalid Email"
            );
        }

        if (repository.existsByEmail(
                guest.getEmail())) {

            throw new InvalidGuestException(
                    "Email Already Registered"
            );
        }
        System.out.println(
                "Guest Registration Completed"
        );
    }
}