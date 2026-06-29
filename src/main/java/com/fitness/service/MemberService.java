package com.fitness.service;

import com.fitness.entity.Member;
import java.util.List;

public interface MemberService {
    List<Member> findAll();
    Member findById(Integer id);
    void add(Member member);
    void update(Member member);
    void delete(Integer id);
}