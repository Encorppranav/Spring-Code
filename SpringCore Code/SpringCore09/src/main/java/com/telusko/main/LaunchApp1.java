package com.telusko.main;

import com.telusko.config.JavaConfiguration;
import com.telusko.service.Greetings;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LaunchApp1 {
    public static void main(String[] args) {

        ApplicationContext container = new AnnotationConfigApplicationContext(JavaConfiguration.class);

      Greetings greet  =  container.getBean(Greetings.class);

        System.out.println(greet.generateGreetings("Pranav"));

    }
}
