package com.fitness.controller;

import com.fitness.entity.Member;
import com.fitness.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.annotation.Resource;
import java.util.List;

// MVC控制器注解，纳入Spring容器
@Controller
@RequestMapping("/member")
public class MemberController {

    // 注入业务对象
    @Resource
    private MemberService memberService;

    // 会员列表页面
    @GetMapping("/list")
    public String memberList(Model model){
        List<Member> memberList = memberService.findAll();
        model.addAttribute("memberList",memberList);
        return "memberList";
    }

    // 跳转新增页面
    @GetMapping("/toAdd")
    public String toAdd(){
        return "addMember";
    }

    // 执行新增会员
    @PostMapping("/add")
    public String addMember(Member member){
        memberService.add(member);
        return "redirect:/member/list";
    }

    // 删除会员
    @GetMapping("/delete")
    public String delete(@RequestParam Integer id){
        memberService.delete(id);
        return "redirect:/member/list";
    }
}