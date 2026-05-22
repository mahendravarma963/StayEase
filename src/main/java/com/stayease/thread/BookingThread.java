package com.stayease.thread;

import com.stayease.model.entity.BookingEntity;
import com.stayease.service.BookingService;

public class BookingThread extends Thread {

    private final BookingEntity booking;

    public BookingThread(BookingEntity booking) {
        this.booking = booking;
    }

    @Override
    public void run() {

        BookingService service =
                new BookingService();

        service.createBooking(booking);

        System.out.println(
                Thread.currentThread().getName()
                        + " Booking Processed"
        );
    }
}