package guru.springframework.spring7_rest_mvc.controllers;

import guru.springframework.spring7_rest_mvc.entities.Customer;
import guru.springframework.spring7_rest_mvc.mappers.CustomerMapper;
import guru.springframework.spring7_rest_mvc.model.CustomerDTO;
import guru.springframework.spring7_rest_mvc.repositories.CustomerRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.test.annotation.Rollback;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
public class CustomerControllerIT {
  @Autowired
  CustomerController customerController;

  @Autowired
  CustomerRepository customerRepository;

  @Autowired
  CustomerMapper customerMapper;

  @Test
  void testDeleteNotFound() {
    assertThrows(NotFoundException.class, () -> {
      customerController.deleteByCustomerId(UUID.randomUUID());
    });
  }

  @Rollback
  @Transactional
  @Test
  void testDeleteCustomerByIdFound() {
    Customer customer = customerRepository.findAll().get(0);

    ResponseEntity<?> responseEntity = customerController.deleteByCustomerId(customer.getId());
    assertThat(responseEntity.getStatusCode().value()).isEqualTo(204);

    assertThat(customerRepository.findById(customer.getId()).isEmpty());
  }

  @Test
  void testUpdateNotFound() {
    assertThrows(NotFoundException.class, () -> {
      customerController.updateCustomerById(UUID.randomUUID(), CustomerDTO.builder().build());
    });
  }

  @Test
  void testUpdateExistingCustomer() {
    var customer = customerRepository.findAll().get(0);
    CustomerDTO customerDTO = customerMapper.customerToCustomerDto(customer);
    customerDTO.setId(null);
    customerDTO.setVersion(null);
    final String customerName = "Updated Customer Name";
    customerDTO.setCustomerName(customerName);

    ResponseEntity<?> responseEntity = customerController.updateCustomerById(customer.getId(), customerDTO);

    assertThat(responseEntity.getStatusCode().value()).isEqualTo(204);

    Customer updatedCustomer = customerRepository.findById(customer.getId()).get();
    assertThat(updatedCustomer.getCustomerName()).isEqualTo(customerName);
  }

  @Rollback
  @Transactional
  @Test
  void testSaveNewCustomer() {
    CustomerDTO customerDTO = CustomerDTO.builder()
            .customerName("New Customer")
            .build();

    var responseEntity = customerController.handlePost(customerDTO);

    assertThat(responseEntity.getStatusCode().value()).isEqualTo(201);
    assertThat(responseEntity.getHeaders().getLocation()).isNotNull();
  }

  @Test
  void testCustomerIdNotFound() {
    assertThrows(NotFoundException.class, () -> {
      customerController.getCustomerById(UUID.randomUUID());
    });
  }

  @Test
  void testListCustomers() {
    List<CustomerDTO> dtos = customerController.listCustomers();

    assertThat(dtos.size()).isEqualTo(3);
  }

  @Rollback
  @Transactional
  @Test
  void testEmptyList() {
    customerRepository.deleteAll();
    List<CustomerDTO> dtos = customerController.listCustomers();

    assertThat(dtos.size()).isEqualTo(0);
  }
}
