package com.fitness.mapper;

import com.fitness.entity.Member;
import java.util.List;

public interface MemberMapper {
    List<Member> selectAll();
    Member selectById(Integer id);
    int insert(Member member);
    int update(Member member);
    int deleteById(Integer id);
}