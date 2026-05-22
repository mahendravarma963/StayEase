package com.stayease.main;

import com.stayease.exception.GlobalExceptionHandler;
import com.stayease.model.entity.PaymentEntity;
import com.stayease.service.PaymentService;

import java.math.BigDecimal;

public class PaymentTest {

    public static void main(String[] args) {

        try {
            PaymentEntity payment = new PaymentEntity();

            payment.setBookingId(6L);
            payment.setAmount(new BigDecimal("3000.00"));

            PaymentService service = new PaymentService();

          //  service.makePayment(payment);
          //  service.viewAllPayments();
            service.showTotalRevenue();


        } catch (Exception e) {

            GlobalExceptionHandler.handle(e);
        }
    }
}