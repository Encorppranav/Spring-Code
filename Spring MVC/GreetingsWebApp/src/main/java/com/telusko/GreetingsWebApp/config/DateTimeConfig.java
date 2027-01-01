package com.telusko.GreetingsWebApp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Configuration
public class DateTimeConfig
{
    @Bean
    public LocalTime generateTime(){return LocalTime.now();}
}
