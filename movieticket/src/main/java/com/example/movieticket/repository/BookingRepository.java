package com.example.movieticket.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.movieticket.entity.Booking;
public interface BookingRepository extends JpaRepository<Booking,Long> { boolean existsByMovieId(Long movieId); List<Booking> findAllByOrderByBookingDateDesc(); }
