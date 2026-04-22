package com.example.movie.jpa.Controller;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.movie.jpa.Entity.Booking;
import com.example.movie.jpa.Service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    BookingService service;

    @PostMapping("/add")
    public Booking add(@RequestBody Booking b) {
        Booking r = service.saveBooking(b);
        return r;
    }

    @GetMapping("/all")
    public List<Booking> getAll() {
        List<Booking> list = service.showAll();
        return list;
    }

    @GetMapping("/{id}")
    public Booking get(@PathVariable int id) {
        Booking b = service.search(id);
        return b;
    }

    @PutMapping("/cancel/{id}")
    public String cancel(@PathVariable int id) {
        String msg = service.cancel(id);
        return msg;
    }

    @GetMapping("/member/{memberId}")
    public List<Booking> getByMember(@PathVariable int memberId) {
        List<Booking> list = service.getByMember(memberId);
        return list;
    }
}