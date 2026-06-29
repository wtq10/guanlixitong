package com.fitness.service.impl;

import com.fitness.entity.Member;
import com.fitness.mapper.MemberMapper;
import com.fitness.service.MemberService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {

    @Resource
    private MemberMapper memberMapper;

    @Override
    public List<Member> findAll() {
        return memberMapper.selectAll();
    }

    @Override
    public Member findById(Integer id) {
        return memberMapper.selectById(id);
    }

    @Override
    @Transactional
    public void add(Member member) {
        memberMapper.insert(member);
    }

    @Override
    @Transactional
    public void update(Member member) {
        memberMapper.update(member);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        memberMapper.deleteById(id);
    }
}