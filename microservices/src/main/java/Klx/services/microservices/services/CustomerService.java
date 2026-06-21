package Klx.services.microservices.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Klx.services.microservices.model.Customer;
import Klx.services.microservices.repository.CustomerRepository;

@Service
public class CustomerService {
    // CRUD operations for Customer entity
    @Autowired
    private CustomerRepository repository;

    public List<Customer> getAll() {
        return repository.findAll();
    }

    public Optional<Customer> getById(Integer id) {
    return repository.findById(id);
}

    public Customer save(Customer c) {
        return repository.save(c);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
  }
