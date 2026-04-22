package com.example.movie.jpa.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.movie.jpa.Entity.Booking;
import com.example.movie.jpa.Entity.Member;
import com.example.movie.jpa.Entity.Movie;
import com.example.movie.jpa.Repository.BookingRepo;
import com.example.movie.jpa.Repository.MemberRepo;
import com.example.movie.jpa.Repository.MovieRepo;

@Service
public class BookingService {

    @Autowired
    BookingRepo repo;

    @Autowired
    MemberRepo mrepo;

    @Autowired
    MovieRepo mvrepo;

    public Booking saveBooking(Booking b) {

        Member m = mrepo.findById(b.getMember().getMemberId()).orElse(null);
        Movie mv = mvrepo.findById(b.getMovie().getMovieId()).orElse(null);

        if (m != null && mv != null) {

            b.setMember(m);
            b.setMovie(mv);

            double total = b.getNoOfSeats() * mv.getTicketPrice();

            if (b.getNoOfSeats() >= 5) {
                total = total * 0.9;
            }

            b.setTotalAmount(total);
            b.setBookingStatus("CONFIRMED");

            Booking r = repo.save(b);
            return r;
        }

        return null;
    }

    public List<Booking> showAll() {
        List<Booking> list = repo.findAll();
        return list;
    }

    public Booking search(int id) {
        Booking b = repo.findById(id).orElse(null);
        return b;
    }

    public String cancel(int id) {

        Booking b = repo.findById(id).orElse(null);

        if (b != null) {
            b.setBookingStatus("CANCELLED");
            repo.save(b);
            return "Booking cancelled";
        } else {
            return "Booking not found";
        }
    }
    
    public List<Booking> getByMember(int memberId) {
        List<Booking> list = repo.findAll();
        List<Booking> res = list.stream()
                .filter(b -> b.getMember().getMemberId() == memberId)
                .toList();
        return res;
    }
}