package com.projectcuagiang.services;

import com.projectcuagiang.payload.PaymentDetails;

public interface PaymentService {

    public PaymentDetails CreateOrder(Double amount);

}
