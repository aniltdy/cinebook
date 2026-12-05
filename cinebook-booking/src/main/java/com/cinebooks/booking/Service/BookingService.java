package com.cinebooks.booking.Service;

import com.cinebooks.booking.Dto.BookingRequest;
import com.cinebooks.booking.Dto.BookingResponse;
import com.cinebooks.booking.Entity.Booking;
import com.cinebooks.booking.Movie.Dto.MovieResponse;
import com.cinebooks.booking.Movie.client.MovieClient;
import com.cinebooks.booking.Repository.BookingRepository;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
@Getter
@Setter
public class BookingService {

    private final BookingRepository bookingRepository;

    private final MovieClient movieClient;

    public BookingService(BookingRepository bookingRepository, MovieClient movieClient) {
        this.bookingRepository = bookingRepository;
        this.movieClient = movieClient;
    }

//    private static final BigDecimal TICKET_PRICE = new BigDecimal("250.00");

    public BookingResponse CreateBooking(BookingRequest request) {
        //Get movie details from Movie Service
        MovieResponse movie = movieClient.getMovieById(request.getMovieId());

        //Calculate total amount using the movie ticket price
        BigDecimal totalAmount = movie.getTicketPrice()
                .multiply(BigDecimal.valueOf(request.getNumberOfTickets()));

        Booking booking = new Booking();
        booking.setUserId(request.getUserId());
        booking.setMovieId(request.getMovieId());
        booking.setShowDate(request.getShowDate());
        booking.setShowTime(request.getShowTime());
        booking.setNumberOfTickets(request.getNumberOfTickets());
        booking.setTotalAmount(totalAmount);
        booking.setBookingStatus("PENDING");
        Booking saveBooking = bookingRepository.save(booking);
        return convertToResponse(saveBooking);
    }

    public List<BookingResponse> getAllBookings() {
        List<Booking> bookings = bookingRepository.findAll();
        return bookings.stream().map(this::convertToResponse).toList();
    }

    public BookingResponse getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found"));
        return convertToResponse(booking);
    }

    public BookingResponse cancelBooking(Long id) throws ResponseStatusException {
        Booking booking = bookingRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found"));
        if ("CANCELLED".equals(booking.getBookingStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Booking is already cancelled");
        }
        booking.setBookingStatus("CANCELLED");
        Booking updatedBooking = bookingRepository.save(booking);
        return convertToResponse(updatedBooking);
    }

    private BookingResponse convertToResponse(Booking booking) {
        return new BookingResponse(booking.getId(), booking.getUserId(), booking.getMovieId(),
                booking.getShowDate(), booking.getShowTime(), booking.getNumberOfTickets()
                , booking.getTotalAmount(), booking.getBookingStatus());
    }
}
