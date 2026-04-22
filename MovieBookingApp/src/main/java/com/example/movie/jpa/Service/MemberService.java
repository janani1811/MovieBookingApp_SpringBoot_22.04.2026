package com.example.movie.jpa.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.movie.jpa.Entity.Member;
import com.example.movie.jpa.Repository.MemberRepo;


@Service
public class MemberService {

    @Autowired
    MemberRepo repo;

    public Member save(Member m) {
        Member r = repo.save(m);
        return r;
    }

    public List<Member> showAll() {
        List<Member> list = repo.findAll();
        return list;
    }

    public Member search(int id) {
        Member m = repo.findById(id).orElse(null);
        return m;
    }

    public String delete(int id) {
        Member m = repo.findById(id).orElse(null);
        if (m != null) {
            repo.deleteById(id);
            return "Member deleted";
        } else {
            return "Member not found";
        }
    }
    
    
}