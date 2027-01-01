package com.telusko.SpringCRMWebApp.service;

import com.telusko.SpringCRMWebApp.model.Customer;

import java.util.List;
import java.util.Optional;

public interface ICustomerService
{
    public List<Customer> getCustomerInfo();
    public void registerCustomer(Customer customer);
    public Optional<Customer> fetchCustomerById(Integer id);
    public void deleteCustomerRecord(Integer id);
}
