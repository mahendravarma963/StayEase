package com.stayease.repository.jpa;

import com.stayease.config.HibernateConfig;
import com.stayease.exception.DatabaseException;
import com.stayease.model.entity.PaymentEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class PaymentJpaRepository {

    public void showTotalRevenue() {

        try (Session session =
                     HibernateConfig.getSessionFactory().openSession()) {

            Object result = session.createQuery(
                            """
                            SELECT SUM(p.amount)
                            FROM PaymentEntity p
                            WHERE p.paymentStatus = 'COMPLETED'
                            """
                    )
                    .getSingleResult();

            System.out.println(
                    "Total Revenue: ₹" + result
            );

        } catch (Exception e) {

            throw new DatabaseException(
                    "Failed To Generate Revenue Report"
            );
        }
    }

    public void getAllPayments() {

        try (Session session =
                     HibernateConfig.getSessionFactory().openSession()) {

            session.createQuery(
                            "FROM PaymentEntity",
                            PaymentEntity.class
                    )
                    .list()
                    .forEach(payment -> System.out.println(
                            payment.getPaymentId()
                                    + " | Booking: "
                                    + payment.getBookingId()
                                    + " | Amount: "
                                    + payment.getAmount()
                                    + " | Status: "
                                    + payment.getPaymentStatus()
                    ));

        } catch (Exception e) {

            throw new DatabaseException(
                    "Failed To Fetch Payments"
            );
        }
    }

    public void savePayment(PaymentEntity payment) {

        Transaction transaction = null;

        try (Session session =
                     HibernateConfig.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(payment);

            transaction.commit();

            System.out.println("Payment Saved Successfully");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            throw new DatabaseException(
                    "Failed To Save Payment"
            );
        }
    }
}
