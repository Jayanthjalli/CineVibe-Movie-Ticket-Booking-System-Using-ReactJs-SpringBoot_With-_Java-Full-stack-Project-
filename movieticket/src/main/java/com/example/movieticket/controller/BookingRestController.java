package com.example.movieticket.controller;
import java.util.*; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import jakarta.validation.Valid;
import com.example.movieticket.dto.*; import com.example.movieticket.entity.Booking; import com.example.movieticket.repository.BookingRepository; import com.example.movieticket.service.BookingService;
@RestController @RequestMapping("/api/bookings") public class BookingRestController {
 private final BookingRepository bookings; private final BookingService service;
 public BookingRestController(BookingRepository b,BookingService s){bookings=b;service=s;}
 private BookingResponse dto(Booking b){return new BookingResponse(b.getId(),b.getCustomerName(),b.getMobile(),b.getSeatsBooked(),b.getTotalAmount(),b.getBookingDate(),b.getMovie().getId(),b.getMovie().getMovieName());}
 @GetMapping public List<BookingResponse> all(){return bookings.findAllByOrderByBookingDateDesc().stream().map(this::dto).toList();}
 @PostMapping public ResponseEntity<BookingResponse> create(@Valid @RequestBody BookingRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(dto(service.bookTicket(r.customerName(),r.mobile(),r.seatsBooked(),r.movieId())));}
 @DeleteMapping("/{id}") public ResponseEntity<Void> cancel(@PathVariable Long id){service.cancel(id);return ResponseEntity.noContent().build();}
}
