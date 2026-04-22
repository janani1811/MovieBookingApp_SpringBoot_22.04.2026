package com.example.movie.jpa.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.movie.jpa.Entity.Movie;
import com.example.movie.jpa.Repository.MovieRepo;

@Service
public class MovieService {

    @Autowired
    MovieRepo repo;

 
    public Movie save(Movie m) {
        Movie r = repo.save(m);
        return r;
    }

    public List<Movie> showAll() {
        List<Movie> list = repo.findAll();
        return list;
    }

    public Movie search(int id) {
        Movie m = repo.findById(id).orElse(null);
        return m;
    }


    public String delete(int id) {
        Movie m = repo.findById(id).orElse(null);
        if (m != null) {
            repo.deleteById(id);
            return "Movie deleted";
        } else {
            return "Movie not found";
        }
    }
    
    public List<Movie> getByLanguage(String lang) {
        List<Movie> list = repo.findAll();
        List<Movie> res = list.stream()
                .filter(m -> m.getLanguage().equalsIgnoreCase(lang))
                .toList();
        return res;
    }
    
    public List<Movie> getByGenre(String genre) {
        List<Movie> list = repo.findAll();
        List<Movie> res = list.stream()
                .filter(m -> m.getGenre().equalsIgnoreCase(genre))
                .toList();
        return res;
    }
    
    public Movie updatePrice(int id, double price) {
        Movie m = repo.findById(id).orElse(null);
        if (m != null) {
            m.setTicketPrice(price);
            Movie r = repo.save(m);
            return r;
        }
        return null;
    }
}
