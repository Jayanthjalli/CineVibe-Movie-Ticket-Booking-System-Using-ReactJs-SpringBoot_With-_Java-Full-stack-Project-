package com.example.movieticket.entity;
import jakarta.persistence.*; import java.math.BigDecimal; import java.time.LocalDateTime;
@Entity @Table(name="bookings") public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="customer_name",nullable=false) private String customerName;
 @Column(nullable=false) private String mobile;
 @Column(name="seats_booked",nullable=false) private Integer seatsBooked;
 @Column(name="total_amount") private BigDecimal totalAmount;
 @Column(name="booking_date") private LocalDateTime bookingDate;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="movie_id",nullable=false) private Movie movie;
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
 public String getMobile(){return mobile;} public void setMobile(String v){mobile=v;}
 public Integer getSeatsBooked(){return seatsBooked;} public void setSeatsBooked(Integer v){seatsBooked=v;}
 public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal v){totalAmount=v;}
 public LocalDateTime getBookingDate(){return bookingDate;} public void setBookingDate(LocalDateTime v){bookingDate=v;}
 public Movie getMovie(){return movie;} public void setMovie(Movie v){movie=v;}
}
