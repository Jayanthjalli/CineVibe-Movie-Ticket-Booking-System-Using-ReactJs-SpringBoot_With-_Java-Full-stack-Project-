package com.example.movieticket.dto;
import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
public record MovieRequest(@NotBlank String movieName,@NotBlank String language,@NotBlank String genre,@NotNull @DecimalMin("0.01") BigDecimal price,@NotNull @Min(1) Integer totalSeats,String description,String posterUrl,Integer durationMinutes,String certificate) {}
