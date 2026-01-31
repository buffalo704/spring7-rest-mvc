package guru.springframework.spring7_rest_mvc.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import guru.springframework.spring7_rest_mvc.model.Customer;

public interface CustomerService {

    List<Customer> listCustomers();

    Optional<Customer> getCustomerById(UUID id);

    Customer saveNewCustomer(Customer customer);

    void updateCustomerById(UUID customerId, Customer customer);

    void deleteByCustomerId(UUID customerId);
    
    void patchCustomerById(UUID customerId, Customer customer);
}
