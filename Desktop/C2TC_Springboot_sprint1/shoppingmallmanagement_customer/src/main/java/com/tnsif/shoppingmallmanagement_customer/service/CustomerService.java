package com.tnsif.shoppingmallmanagement_customer.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tnsif.shoppingmallmanagement_customer.entity.Customer;
import com.tnsif.shoppingmallmanagement_customer.repository.CustomerRepository;

@Service
@Transactional
public class CustomerService {

    @Autowired
    private CustomerRepository repo;

    public List<Customer> listAll() {
        return repo.findAll();
    }

    public Customer save(Customer customer) {
        return repo.save(customer);
    }

    public Customer get(Integer id) {
        return repo.findById(id)
                   .orElseThrow(() -> new NoSuchElementException("Customer not found with id: " + id));
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }

    public Customer update(Customer customer) {
        return repo.save(customer);
    }
}
