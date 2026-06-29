package com.fitness.test;

import com.fitness.config.TestSpringConfig;
import com.fitness.entity.Member;
import com.fitness.service.MemberService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import javax.annotation.Resource;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
// 改成测试专用配置，不再加载SpringMvcConfig
@ContextConfiguration(classes = TestSpringConfig.class)
public class MemberTest {
    @Resource
    private MemberService memberService;

    @Test
    public void testFindAll(){
        List<Member> list = memberService.findAll();
        for (Member m : list) {
            System.out.println(m);
        }
    }
}