package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // 컨트롤러 어노테이션
public class firstController {

    @GetMapping("/hi") // url 요청 접수
    public String niceToMeetYou(Model model){ // Model 객체 받아오기
        model.addAttribute("userName", "thku"); // 모델 변수 등록
        return "greetings"; // greetings.mustache 파일 반환
    }

    @GetMapping("/bye")
    public String seeYouNext(Model model){
        model.addAttribute("userName", "thku");
        return "goodbye";
    }
}
