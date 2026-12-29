package com.example.movieticket.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
public record BookingRequest(@NotBlank String customerName,@NotBlank @Pattern(regexp="[-0-9+() ]{7,20}",message="Enter a valid mobile number") String mobile,@NotNull @Min(1) Integer seatsBooked,@NotNull Long movieId) {}
