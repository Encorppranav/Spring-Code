package com.telusko.SpringBoot01.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalTime;

@Configuration
public class Config {

    public Config()
    {
        System.out.println("Config Bean Created!!");
    }

    @Bean
    public LocalTime currentTime()
    {
        return LocalTime.now();
    }

}
