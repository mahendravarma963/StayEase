package com.stayease.thread;

import com.stayease.model.entity.PaymentEntity;
import com.stayease.service.PaymentService;

public class PaymentThread extends Thread {

    private final PaymentEntity payment;

    public PaymentThread(PaymentEntity payment) {
        this.payment = payment;
    }

    @Override
    public void run() {

        PaymentService service =
                new PaymentService();

        service.makePayment(payment);

        System.out.println(
                Thread.currentThread().getName()
                        + " Payment Processed"
        );
    }
}