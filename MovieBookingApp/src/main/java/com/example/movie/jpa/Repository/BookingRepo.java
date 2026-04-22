package com.example.movie.jpa.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.movie.jpa.Entity.Booking;

public interface BookingRepo extends JpaRepository<Booking, Integer>{

}
