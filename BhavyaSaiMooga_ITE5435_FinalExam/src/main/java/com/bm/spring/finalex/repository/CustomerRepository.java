package com.bm.spring.finalex.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.bm.spring.finalex.model.Customer;

public interface CustomerRepository extends MongoRepository<Customer, String> {
}
