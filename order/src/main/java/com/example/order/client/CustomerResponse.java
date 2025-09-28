package com.example.order.client;

public record CustomerResponse(
        String id,
        String firstname,
        String lastname,
        String email
) {

}