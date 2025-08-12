package com.bm.spring.finalex.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.bm.spring.finalex.model.Payment;

public interface PaymentRepository extends MongoRepository<Payment, String> {
}
