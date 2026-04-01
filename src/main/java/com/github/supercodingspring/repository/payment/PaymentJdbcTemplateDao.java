package com.github.supercodingspring.repository.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PaymentJdbcTemplateDao implements PaymentRepository{
    private final JdbcTemplate jdbcTemplate;

    public PaymentJdbcTemplateDao(@Qualifier("jdbcTemplate2") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    @Override
    public void makePayment(Integer userId, Integer reservationId) {
        jdbcTemplate.update("INSERT INTO payment(passenger_id, reservation_id) VALUES (?, ?)", userId, reservationId);
    }
}
