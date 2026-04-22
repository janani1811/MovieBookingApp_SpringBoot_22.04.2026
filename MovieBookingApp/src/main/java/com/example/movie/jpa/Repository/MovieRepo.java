package com.example.movie.jpa.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.movie.jpa.Entity.Movie;

public interface MovieRepo extends JpaRepository<Movie, Integer> {

}
