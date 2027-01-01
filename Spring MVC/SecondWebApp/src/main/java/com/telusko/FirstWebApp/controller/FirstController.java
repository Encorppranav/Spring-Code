package com.telusko.FirstWebApp.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
@RequestMapping("/telusko")
public class FirstController
{

    @GetMapping("/welcome")
    public String generateSomeResponse(Model model)
    {
        model.addAttribute("info","Hey I succesfully generated a message on my application");

        return "Home";
    }


    @GetMapping("/skill")
    public String displaySomeImoMsg(Map<String,Object> map)
    {
        map.put("msg","Focus is the most important skill");
        return "Focus";
    }


//    @GetMapping("/getinfo")
//    public String generateQuery(@RequestParam("name") String n, @RequestParam("course") String c, Map<String,Object> model)
//    {
//        String info = "Hii "+ n + "I hope you learning this "+ c +" course in an better way";
//        model.put("msg",info);
//
//        return "Home";
//
//
//
//    }


}
