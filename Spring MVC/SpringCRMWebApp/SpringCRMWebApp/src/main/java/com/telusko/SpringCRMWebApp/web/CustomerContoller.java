package com.telusko.SpringCRMWebApp.web;

import com.telusko.SpringCRMWebApp.model.Customer;
import com.telusko.SpringCRMWebApp.service.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

//@Controller
@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class CustomerContoller
{
// public void setService(@Autowired ICustomerService service)
// {
//     this.service = service;
// }

    @Autowired
    ICustomerService service;

    @GetMapping("/customerpage")

    public List<Customer> getData(Model model)
    {
        return service.getCustomerInfo();
    }

    @PostMapping("/addcustomerinfo")

    public void saveData(@RequestBody Customer customer)
    {
        service.registerCustomer(customer);
    }

    @GetMapping("/customerpage/{id}")
    public Optional<Customer> updateData(@PathVariable("id") Integer id)
    {
        return service.fetchCustomerById(id);
    }

    @DeleteMapping("/deletecustomerrecord/{id}")
    public void deleteData(@PathVariable Integer id)
    {
        service.deleteCustomerRecord(id);
    }


}
