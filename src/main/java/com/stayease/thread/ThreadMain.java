package com.stayease.thread;

import com.stayease.model.entity.BookingEntity;
import com.stayease.model.entity.PaymentEntity;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ThreadMain {

    public static void main(String[] args) {

        BookingEntity booking =
                new BookingEntity();

        booking.setGuestId(2L);
        booking.setRoomId(3L);
        booking.setCheckInDate(LocalDate.now());
        booking.setCheckOutDate(
                LocalDate.now().plusDays(2)
        );

        PaymentEntity payment =
                new PaymentEntity();

        payment.setBookingId(6L);
        payment.setAmount(
                new BigDecimal("3000")
        );

        BookingThread bookingThread =
                new BookingThread(booking);

        PaymentThread paymentThread =
                new PaymentThread(payment);

        bookingThread.start();
        paymentThread.start();
    }
}