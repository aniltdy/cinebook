package com.cinebooks.booking.Dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookingRequest {
    @NotNull(message = "User ID is Required")
    @Positive(message = "User ID must be Positive")
    private Long userId;

    @NotNull(message = "Movie ID is Required")
    @Positive(message = "Movie ID must be Positive")
    private Long movieId;

    @NotNull(message = "Show date is Required")
    @FutureOrPresent(message = "Show date cannot be in the past")
    private LocalDate showDate;

    @NotNull(message = "Show time is Required")
    private LocalTime showTime;

    @NotNull(message = "Number of tickets is Required")
    @Positive(message = "Number of tickets must be Positive")
    private Integer numberOfTickets;

}
