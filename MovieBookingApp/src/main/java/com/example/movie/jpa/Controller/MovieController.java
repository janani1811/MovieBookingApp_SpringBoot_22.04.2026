package com.example.movie.jpa.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.movie.jpa.Entity.Movie;
import com.example.movie.jpa.Service.MovieService;

@RestController
@RequestMapping("/movie")
public class MovieController {

    @Autowired
    MovieService service;

    @PostMapping("/add")
    public Movie add(@RequestBody Movie m) {
        Movie r = service.save(m);
        return r;
    }

    @GetMapping("/all")
    public List<Movie> getAll() {
        List<Movie> list = service.showAll();
        return list;
    }

    @GetMapping("/{id}")
    public Movie get(@PathVariable int id) {
        Movie m = service.search(id);
        return m;
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        String msg = service.delete(id);
        return msg;
    }
    
    @GetMapping("/language/{lang}")
    public List<Movie> byLanguage(@PathVariable String lang) {
        List<Movie> list = service.getByLanguage(lang);
        return list;
    }
    
    @GetMapping("/genre/{genre}")
    public List<Movie> byGenre(@PathVariable String genre) {
        List<Movie> list = service.getByGenre(genre);
        return list;
    }
    
    @PutMapping("/updatePrice/{id}/{price}")
    public Movie updatePrice(@PathVariable int id, @PathVariable double price) {
        Movie m = service.updatePrice(id, price);
        return m;
    }
}