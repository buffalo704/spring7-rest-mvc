package guru.springframework.spring7_rest_mvc.mappers;

import org.mapstruct.Mapper;

import guru.springframework.spring7_rest_mvc.entities.Customer;
import guru.springframework.spring7_rest_mvc.model.CustomerDTO;

@Mapper
public interface CustomerMapper {

    Customer customerDtoToCustomer(CustomerDTO dto);

    CustomerDTO customerToCustomerDto(Customer customer);
}
