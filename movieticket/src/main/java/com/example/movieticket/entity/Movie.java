package com.example.movieticket.entity;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.math.BigDecimal;
@Entity @Table(name="movies") public class Movie {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Column(name="movie_name",nullable=false) private String movieName;
 @NotBlank private String language; @NotBlank private String genre;
 @NotNull @DecimalMin("0.01") private BigDecimal price;
 @NotNull @Min(1) @Column(name="total_seats") private Integer totalSeats;
 @Column(name="available_seats") private Integer availableSeats;
 @Column(length=1000) private String description;
 @Column(length=1000) private String posterUrl;
 private Integer durationMinutes; private String certificate;
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getMovieName(){return movieName;} public void setMovieName(String v){movieName=v;}
 public String getLanguage(){return language;} public void setLanguage(String v){language=v;}
 public String getGenre(){return genre;} public void setGenre(String v){genre=v;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
 public Integer getTotalSeats(){return totalSeats;} public void setTotalSeats(Integer v){totalSeats=v;}
 public Integer getAvailableSeats(){return availableSeats;} public void setAvailableSeats(Integer v){availableSeats=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getPosterUrl(){return posterUrl;} public void setPosterUrl(String v){posterUrl=v;}
 public Integer getDurationMinutes(){return durationMinutes;} public void setDurationMinutes(Integer v){durationMinutes=v;}
 public String getCertificate(){return certificate;} public void setCertificate(String v){certificate=v;}
 @PrePersist public void initSeats(){if(availableSeats==null) availableSeats=totalSeats;}
}
