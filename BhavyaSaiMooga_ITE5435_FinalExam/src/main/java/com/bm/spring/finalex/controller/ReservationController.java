package com.bm.spring.finalex.controller;

import com.bm.spring.finalex.model.Customer;
import com.bm.spring.finalex.model.Payment;
import com.bm.spring.finalex.model.Reservation;
import com.bm.spring.finalex.repository.CustomerRepository;
import com.bm.spring.finalex.repository.PaymentRepository;
import com.bm.spring.finalex.repository.ReservationRepository;
import com.fasterxml.jackson.databind.json.JsonMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@Controller
public class ReservationController {
    @Autowired
    private ReservationRepository reservationRepo;
    @Autowired
    private CustomerRepository customerRepo;
    @Autowired
    private PaymentRepository paymentRepo;

    // Form page
    @GetMapping("/reservation")
    public String showForm(Model model) {
        model.addAttribute("reservation", new Reservation());
        model.addAttribute("customer", new Customer());
        model.addAttribute("payment", new Payment());
        return "reservation-form";
    }

    // Form submission - keeps your existing POST method
    @PostMapping("/reservation")
    @ResponseBody
    public String submitForm(@ModelAttribute Reservation reservation, @ModelAttribute Customer customer, @ModelAttribute Payment payment) {
        reservationRepo.save(reservation);
        customer.setReservation(reservation.getId());
        customerRepo.save(customer);
        paymentRepo.save(payment);

        JsonMapper mapper = new JsonMapper();
        HashMap<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("reservationId", reservation.getId());
        try {
            return mapper.writeValueAsString(response);
        } catch (Exception e) {
            return "{\"status\": \"error\", \"message\": \"JSON conversion failed\"}";
        }
    }

    // New API endpoint to get all reservations
    @GetMapping("/api/reservations")
    @ResponseBody
    public List<Reservation> getAllReservations() {
        return reservationRepo.findAll();
    }

    // New API endpoint to get all customers
    @GetMapping("/api/customers")
    @ResponseBody
    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    // New API endpoint to get all payments
    @GetMapping("/api/payments")
    @ResponseBody
    public List<Payment> getAllPayments() {
        return paymentRepo.findAll();
    }
}
