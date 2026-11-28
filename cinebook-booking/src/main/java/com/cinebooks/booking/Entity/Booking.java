package com.cinebooks.booking.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long movieId;
    private LocalDate showDate;
    private LocalTime showTime;
    private Integer numberOfTickets;

    @Column(precision = 10, scale = 2)
    private BigDecimal totalAmount;
    private String bookingStatus = "PENDING";

}
