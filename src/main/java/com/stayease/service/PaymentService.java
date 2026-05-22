package com.stayease.service;

import com.stayease.exception.InvalidGuestException;
import com.stayease.model.entity.PaymentEntity;
import com.stayease.model.enums.PaymentStatus;
import com.stayease.repository.jpa.PaymentJpaRepository;

import java.time.LocalDateTime;

public class PaymentService {

    private final PaymentJpaRepository repository =
            new PaymentJpaRepository();

    public void showTotalRevenue() {
        repository.showTotalRevenue();
    }

    public void viewAllPayments() {
        repository.getAllPayments();
    }

    public void makePayment(PaymentEntity payment) {

        if (payment.getBookingId() == null) {
            throw new InvalidGuestException(
                    "Booking Id Cannot Be Empty"
            );
        }

        if (payment.getAmount() == null
                || payment.getAmount().doubleValue() <= 0) {
            throw new InvalidGuestException(
                    "Payment Amount Must Be Greater Than Zero"
            );
        }

        payment.setPaymentStatus(PaymentStatus.COMPLETED);
        payment.setPaymentDate(LocalDateTime.now());

        repository.savePayment(payment);

        System.out.println("Payment Completed Successfully");
    }
}

