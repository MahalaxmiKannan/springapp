package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BookingController {
    @GetMapping("/{bookingId}")
    public String getBookingId(@PathVariable String bookingId){
        return "Details for Booking ID"+bookingId;
    }
}
