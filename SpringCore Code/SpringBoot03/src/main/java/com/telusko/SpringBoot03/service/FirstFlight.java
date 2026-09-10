package com.telusko.SpringBoot03.service;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class FirstFlight implements IDelivery
{
    public FirstFlight()
    {
        System.out.println("FirstFlight Bean Created");
    }

    public Boolean deliveryTheProduct(Double amount)
    {
        System.out.println("Product delivered by Firstflight");

        return true;
    }
}
