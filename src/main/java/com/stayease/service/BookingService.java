package com.stayease.service;

import com.stayease.exception.InvalidGuestException;
import com.stayease.model.entity.BookingEntity;
import com.stayease.model.enums.BookingStatus;
import com.stayease.model.enums.RoomStatus;
import com.stayease.repository.jdbc.RoomJdbcRepository;
import com.stayease.repository.jpa.BookingJpaRepository;

public class BookingService {
    private final RoomJdbcRepository roomRepository =
            new RoomJdbcRepository();

    private final BookingJpaRepository repository =
            new BookingJpaRepository();

    public void cancelBooking(Long bookingId) {

        BookingEntity booking =
                repository.findBookingById(bookingId);

        if (booking == null) {
            throw new InvalidGuestException(
                    "Booking Not Found"
            );
        }

        if (booking.getBookingStatus()
                == BookingStatus.CANCELLED) {

            throw new InvalidGuestException(
                    "Booking Already Cancelled"
            );
        }

        repository.updateBookingStatus(
                bookingId,
                BookingStatus.CANCELLED
        );

        roomRepository.updateRoomStatusById(
                booking.getRoomId(),
                RoomStatus.AVAILABLE
        );

        System.out.println(
                "Booking Cancelled Successfully"
        );
    }

    public void viewAllBookings() {
        repository.getAllBookings();
    }

    public void createBooking(BookingEntity booking) {

        if (booking.getGuestId() == null) {
            throw new InvalidGuestException(
                    "Guest Id Cannot Be Empty"
            );
        }

        if (booking.getRoomId() == null) {
            throw new InvalidGuestException(
                    "Room Id Cannot Be Empty"
            );
        }

        if (booking.getCheckInDate() == null
                || booking.getCheckOutDate() == null) {
            throw new InvalidGuestException(
                    "Booking Dates Cannot Be Empty"
            );
        }

        if (!booking.getCheckOutDate()
                .isAfter(booking.getCheckInDate())) {
            throw new InvalidGuestException(
                    "Check-out Date Must Be After Check-in Date"
            );
        }

        booking.setBookingStatus(
                BookingStatus.CONFIRMED
        );


        RoomStatus status =
                roomRepository.getRoomStatusById(
                        booking.getRoomId()
                );

        if (status != RoomStatus.AVAILABLE) {
            throw new InvalidGuestException(
                    "Room Is Not Available For Booking"
            );
        }

        repository.saveBooking(booking);

        roomRepository.updateRoomStatusById(
                booking.getRoomId(),
                RoomStatus.OCCUPIED
        );

        System.out.println(
                "Booking Created Successfully"
        );
    }
}