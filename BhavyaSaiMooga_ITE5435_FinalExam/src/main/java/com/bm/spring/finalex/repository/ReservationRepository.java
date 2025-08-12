package com.bm.spring.finalex.repository;



import org.springframework.data.mongodb.repository.MongoRepository;

import com.bm.spring.finalex.model.Reservation;

public interface ReservationRepository extends MongoRepository<Reservation, String> {
}
