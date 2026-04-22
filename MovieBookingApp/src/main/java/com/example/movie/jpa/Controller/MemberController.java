package com.example.movie.jpa.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.movie.jpa.Entity.Member;
import com.example.movie.jpa.Repository.MemberRepo;

import com.example.movie.jpa.Service.MemberService;

@RestController
@RequestMapping("/member")
public class MemberController {

    @Autowired
    MemberService service;

    @PostMapping("/add")
    public Member add(@RequestBody Member m) {
        Member r = service.save(m);
        return r;
    }

    @GetMapping("/all")
    public List<Member> getAll() {
        List<Member> list = service.showAll();
        return list;
    }

    @GetMapping("/{id}")
    public Member get(@PathVariable int id) {
        Member m = service.search(id);
        return m;
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        String msg = service.delete(id);
        return msg;
    }
}