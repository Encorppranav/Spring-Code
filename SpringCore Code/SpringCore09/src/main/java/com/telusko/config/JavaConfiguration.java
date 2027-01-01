package com.telusko.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.telusko")
public class JavaConfiguration {


public JavaConfiguration()
{
    System.out.println("JavaConfig Bean Created");
}

}
