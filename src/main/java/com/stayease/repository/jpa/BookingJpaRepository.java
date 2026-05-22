package com.stayease.repository.jpa;

import com.stayease.config.HibernateConfig;
import com.stayease.exception.DatabaseException;
import com.stayease.model.entity.BookingEntity;
import com.stayease.model.enums.BookingStatus;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class BookingJpaRepository {


    public void updateBookingStatus(
            Long bookingId,
            BookingStatus bookingStatus
    ) {

        Transaction transaction = null;

        try (Session session =
                     HibernateConfig
                             .getSessionFactory()
                             .openSession()) {

            transaction = session.beginTransaction();

            BookingEntity booking =
                    session.get(
                            BookingEntity.class,
                            bookingId
                    );

            if (booking == null) {
                throw new DatabaseException(
                        "Booking Not Found"
                );
            }

            booking.setBookingStatus(bookingStatus);

            transaction.commit();

            System.out.println(
                    "Booking Status Updated Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            throw new DatabaseException(
                    "Failed To Update Booking Status"
            );
        }
    }

    public BookingEntity findBookingById(Long bookingId) {

        try (Session session =
                     HibernateConfig
                             .getSessionFactory()
                             .openSession()) {

            return session.get(
                    BookingEntity.class,
                    bookingId
            );

        } catch (Exception e) {

            throw new DatabaseException(
                    "Failed To Find Booking"
            );
        }
    }

    public void getAllBookings() {

        try (Session session =
                     HibernateConfig
                             .getSessionFactory()
                             .openSession()) {

            session.createQuery(
                            "FROM BookingEntity",
                            BookingEntity.class
                    )
                    .list()
                    .forEach(booking -> System.out.println(
                            booking.getBookingId()
                                    + " | Guest: "
                                    + booking.getGuestId()
                                    + " | Room: "
                                    + booking.getRoomId()
                                    + " | Status: "
                                    + booking.getBookingStatus()
                    ));

        } catch (Exception e) {

            throw new DatabaseException(
                    "Failed To Fetch Bookings"
            );
        }
    }

    public void saveBooking(BookingEntity booking) {

        Transaction transaction = null;

        try (Session session =
                     HibernateConfig
                             .getSessionFactory()
                             .openSession()) {

            transaction = session.beginTransaction();

            session.persist(booking);

            transaction.commit();

            System.out.println("Booking Saved Successfully");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            throw new DatabaseException(
                    "Failed To Save Booking"
            );
        }
    }
}