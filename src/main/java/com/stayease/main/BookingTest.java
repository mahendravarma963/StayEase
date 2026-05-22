package com.stayease.main;

import com.stayease.exception.GlobalExceptionHandler;
import com.stayease.model.entity.BookingEntity;
import com.stayease.service.BookingService;

import java.time.LocalDate;

public class BookingTest {

    public static void main(String[] args) {


        try {
            BookingEntity booking = new BookingEntity();

            booking.setGuestId(2L);
            booking.setRoomId(3L);
            booking.setCheckInDate(LocalDate.now());
            booking.setCheckOutDate(LocalDate.now().plusDays(2));

            BookingService service = new BookingService();

           // service.createBooking(booking);
           // service.viewAllBookings();

            service.cancelBooking(6L);

        } catch (Exception e) {

            GlobalExceptionHandler.handle(e);
        }
    }
}