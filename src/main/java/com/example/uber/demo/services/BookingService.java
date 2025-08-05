package com.example.uber.demo.services;

import com.example.uber.demo.models.Booking;
import com.example.uber.demo.repository.BookingRepository;

import java.util.Optional;

public class BookingService {

    private BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository){
        this.bookingRepository = bookingRepository;
    }


    public Booking findBookingById(Long id){
        Optional<Booking> optionalBooking =  bookingRepository.findById(id);
        if(optionalBooking.isPresent()){
            return optionalBooking.get();
        }
        throw new RuntimeException("Booking Not Found");
    }
}
