package main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LaunchApp1 {
    public static void main(String[] args) {

        ApplicationContext container = new ClassPathXmlApplicationContext("applicationconfig.xml");

         Telusko t = container.getBean(Telusko.class);

         boolean status = t.buyTheCourse(4553.2);

         if(status)
         {
             System.out.println("Successfully Purchased the course");
         }

         else {
             System.out.println("Failed to purchase");
         }
    }
}
