package com.telusko.FirstWebApp.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

@Controller

public class CourseController
{
        @GetMapping("/courseinfo")
        public String generateResponse(Model model)
        {
            model.addAttribute("name","springboot");
            model.addAttribute("price",3000);
            model.addAttribute("description","Telusko springboot course with microservices");
            model.addAttribute("time",6+"months");

            return "course1";
        }

}
