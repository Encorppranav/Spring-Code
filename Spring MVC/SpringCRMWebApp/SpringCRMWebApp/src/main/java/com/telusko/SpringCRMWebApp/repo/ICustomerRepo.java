package com.telusko.SpringCRMWebApp.repo;

import com.telusko.SpringCRMWebApp.model.Customer;
import org.springframework.data.repository.CrudRepository;

public interface ICustomerRepo extends CrudRepository<Customer,Integer>
{
}
