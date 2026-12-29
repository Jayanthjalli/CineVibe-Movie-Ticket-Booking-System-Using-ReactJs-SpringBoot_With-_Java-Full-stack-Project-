package com.example.movieticket.controller;
import java.math.BigDecimal;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.movieticket.repository.BookingRepository;
import com.example.movieticket.repository.MovieRepository;
@RestController @RequestMapping("/api/dashboard") public class DashboardRestController {
 private final MovieRepository movies; private final BookingRepository bookings;
 public DashboardRestController(MovieRepository m,BookingRepository b){movies=m;bookings=b;}
 @GetMapping public Map<String,Object> stats(){var ms=movies.findAll();var bs=bookings.findAll();BigDecimal revenue=bs.stream().map(b->b.getTotalAmount()==null?BigDecimal.ZERO:b.getTotalAmount()).reduce(BigDecimal.ZERO,BigDecimal::add);return Map.of("movieCount",ms.size(),"bookingCount",bs.size(),"availableSeats",ms.stream().mapToInt(m->m.getAvailableSeats()==null?0:m.getAvailableSeats()).sum(),"revenue",revenue);}
}
