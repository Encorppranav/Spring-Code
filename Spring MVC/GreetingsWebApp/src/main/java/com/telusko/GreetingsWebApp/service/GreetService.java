package com.telusko.GreetingsWebApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class GreetService implements IGreetings
{
    @Autowired
    public LocalTime time;




    @Override
    public String generateWish(String name) {

        int hour = time.getHour();

        if(hour < 12 ) return "Good Morning "+ name;

        if( hour < 16) return "Good Afternoon "+ name;

        if( hour < 20) return "Good Evening " + name;

        else return "Good Nigh " + name;
    }
}
