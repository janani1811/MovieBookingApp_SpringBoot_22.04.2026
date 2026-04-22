package com.example.movie.jpa.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.movie.jpa.Entity.Member;

public interface MemberRepo extends JpaRepository<Member, Integer> {

}
