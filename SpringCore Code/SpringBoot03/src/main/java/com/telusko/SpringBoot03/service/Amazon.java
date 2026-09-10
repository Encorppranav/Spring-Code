package com.telusko.SpringBoot03.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class Amazon
{




   private IDelivery service;


        public Amazon(  @Qualifier("fedEx") IDelivery service)
        {
            this.service = service;
            System.out.println("Amazon Bean Created through parameterised constructor injection");

        }



    public Boolean deliverProduct(Double amount)
    {
        return service.deliveryTheProduct(amount);
    }

}
