package com.telusko.service;

import org.springframework.stereotype.Service;

@Service
public class Greetings {

    public Greetings()
    {
        System.out.println("Greetings Bean Created!");
    }

    public String generateGreetings(String name)
    {
      return  "Good wishes to you "  + name ;
    }

}
