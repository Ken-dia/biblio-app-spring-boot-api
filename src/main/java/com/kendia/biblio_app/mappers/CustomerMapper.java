package com.kendia.biblio_app.mappers;

import com.kendia.biblio_app.Models.Customer;
import com.kendia.biblio_app.dtos.CustomerDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDto toCustomerDto(Customer customer);
    Customer toCustomer(CustomerDto customerDto);
}
