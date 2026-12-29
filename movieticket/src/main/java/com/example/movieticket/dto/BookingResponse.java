package com.example.movieticket.dto;
import java.math.BigDecimal; import java.time.LocalDateTime;
public record BookingResponse(Long id,String customerName,String mobile,Integer seatsBooked,BigDecimal totalAmount,LocalDateTime bookingDate,Long movieId,String movieName) {}
