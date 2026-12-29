package com.example.movieticket.dto;
import java.math.BigDecimal;
public record MovieResponse(Long id,String movieName,String language,String genre,BigDecimal price,Integer totalSeats,Integer availableSeats,String description,String posterUrl,Integer durationMinutes,String certificate) {}
