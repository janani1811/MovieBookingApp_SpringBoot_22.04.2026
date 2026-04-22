package com.example.movie.jpa.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
public class Booking {

    @Id
    private int bookingId;

    private LocalDate bookingDate;

    @Positive
    private int noOfSeats;

    private double totalAmount;

    private String bookingStatus;

    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;

    @ManyToOne
    @JoinColumn(name = "movie_id")
    private Movie movie;

   
    public Booking() {}

    public Booking(int bookingId, LocalDate bookingDate, int noOfSeats,
                   double totalAmount, String bookingStatus,
                   Member member, Movie movie) {
        this.bookingId = bookingId;
        this.bookingDate = bookingDate;
        this.noOfSeats = noOfSeats;
        this.totalAmount = totalAmount;
        this.bookingStatus = bookingStatus;
        this.member = member;
        this.movie = movie;
    }

	public int getBookingId() {
		return bookingId;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}

	public LocalDate getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}

	public int getNoOfSeats() {
		return noOfSeats;
	}

	public void setNoOfSeats(int noOfSeats) {
		this.noOfSeats = noOfSeats;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getBookingStatus() {
		return bookingStatus;
	}

	public void setBookingStatus(String bookingStatus) {
		this.bookingStatus = bookingStatus;
	}

	public Member getMember() {
		return member;
	}

	public void setMember(Member member) {
		this.member = member;
	}

	public Movie getMovie() {
		return movie;
	}

	public void setMovie(Movie movie) {
		this.movie = movie;
	}

 
    
}