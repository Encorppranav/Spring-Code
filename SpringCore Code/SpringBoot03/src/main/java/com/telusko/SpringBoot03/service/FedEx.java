package com.telusko.SpringBoot03.service;


import org.springframework.stereotype.Service;

@Service
public class FedEx implements IDelivery
{
    public FedEx()
    {
        System.out.println("FedEx Bean Created");
    }

    public Boolean deliveryTheProduct(Double amount)
    {
        System.out.println("Product delivered by FedEx");

        return true;
    }

}
