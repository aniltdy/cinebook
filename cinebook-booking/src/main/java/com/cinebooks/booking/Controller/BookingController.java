package com.cinebooks.booking.Controller;

import com.cinebooks.booking.Dto.BookingRequest;
import com.cinebooks.booking.Dto.BookingResponse;
import com.cinebooks.booking.Service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public BookingResponse createBookings(@Valid @RequestBody BookingRequest request){
        return bookingService.CreateBooking(request);
    }

    @GetMapping("/getAllBookings")
    public List<BookingResponse> getAllBooking(){
        return bookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    public BookingResponse getBookingsById(@PathVariable Long id){
        return bookingService.getBookingById(id);
    }
    @PutMapping("/{id}/cancel")
    public BookingResponse cancelBookings(@Valid @PathVariable Long id){
        return bookingService.cancelBooking(id);
    }
}
