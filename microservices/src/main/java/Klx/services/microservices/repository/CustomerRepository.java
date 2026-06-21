package Klx.services.microservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Klx.services.microservices.model.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

}
