package com.telusko.SpringCRMWebApp.service;

import com.telusko.SpringCRMWebApp.model.Customer;
import com.telusko.SpringCRMWebApp.repo.ICustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@org.springframework.stereotype.Service
public class Service  implements ICustomerService
{
    @Autowired
    ICustomerRepo repo;

    @Override
    public List<Customer> getCustomerInfo() {
        return (List<Customer>) repo.findAll();
    }

    @Override
    public void registerCustomer(Customer customer) {
        repo.save(customer);
    }

    @Override
    public Optional<Customer> fetchCustomerById(Integer id) {
        return repo.findById(id);
    }

    @Override
    public void deleteCustomerRecord(Integer id) {
        repo.deleteById(id);
    }
}
