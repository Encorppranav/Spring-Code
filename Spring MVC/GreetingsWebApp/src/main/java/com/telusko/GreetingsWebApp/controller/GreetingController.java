package com.telusko.GreetingsWebApp.controller;


import com.telusko.GreetingsWebApp.service.IGreetings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GreetingController
{
    @Autowired
    public IGreetings wish;

    @GetMapping("/greet")
    public String greetSomeone(Model model)
    {
        String greetings = wish.generateWish("Pranav");
        model.addAttribute("greet",greetings);
        return "greeting";
    }
}
