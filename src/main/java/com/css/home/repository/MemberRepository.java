package com.css.home.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.css.home.entity.Member;

public interface MemberRepository extends JpaRepository<Member, Long>{

}
