package com.example.movie.jpa.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Movie {

    @Id
    private int movieId;

    @NotBlank
    private String movieName;

    @NotBlank
    private String language;

    @NotBlank
    private String genre;

    @Positive
    private int duration;

    @Positive
    private double ticketPrice;

   
    public Movie() {
    	
    }

    public Movie(int movieId, String movieName, String language, String genre, int duration, double ticketPrice) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.language = language;
        this.genre = genre;
        this.duration = duration;
        this.ticketPrice = ticketPrice;
    }

	public int getMovieId() {
		return movieId;
	}

	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}

	public String getMovieName() {
		return movieName;
	}

	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public double getTicketPrice() {
		return ticketPrice;
	}

	public void setTicketPrice(double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}


    
}
