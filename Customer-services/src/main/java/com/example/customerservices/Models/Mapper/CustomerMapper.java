package com.example.customerservices.Models.Mapper;

import com.example.customerservices.Models.DTO.Req.CustomerReq;
import com.example.customerservices.Models.DTO.Res.CustomerRes;
import com.example.customerservices.Models.Entities.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "address", ignore = true)
    Customer toEntity(CustomerReq req);
    CustomerRes toResponse(Customer customer);
    List<CustomerRes> toResponseList(List<Customer> customers);
}