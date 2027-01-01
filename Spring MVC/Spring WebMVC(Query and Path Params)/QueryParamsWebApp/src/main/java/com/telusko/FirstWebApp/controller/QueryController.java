package com.telusko.FirstWebApp.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class QueryController
{
    @GetMapping("/getinfo")
    public String getSomeInfo(@RequestParam("name") String n ,@RequestParam("course") String c,Map<String,Object>model )
    {
        String info = "Hii "+ n + "I hope you learning this "+c +" course in an better way";

        model.put("msg",info);

        return "home";


    }


}
