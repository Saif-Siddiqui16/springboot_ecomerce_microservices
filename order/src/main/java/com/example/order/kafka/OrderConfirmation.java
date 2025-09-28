package com.example.order.kafka;

import com.example.order.client.CustomerResponse;
import com.example.order.client.PurchaseResponse;
import com.example.order.model.PaymentMethod;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation (
        String orderReference,
        BigDecimal totalAmount,
        PaymentMethod paymentMethod,
        CustomerResponse customer,
        List<PurchaseResponse> products

) {
}
