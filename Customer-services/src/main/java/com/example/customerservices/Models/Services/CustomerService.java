package com.example.customerservices.Models.Services;

import com.example.customerservices.Models.DTO.Req.CustomerReq;
import com.example.customerservices.Models.DTO.Req.LoginReq;
import com.example.customerservices.Models.DTO.Res.CustomerRes;

import java.util.List;

public interface CustomerService {
    CustomerRes register(CustomerReq req);
    CustomerRes login(LoginReq req);
    List<CustomerRes> findAll();
    CustomerRes findById(Long id);
    CustomerRes update(Long id, CustomerReq req);
    void delete(Long id);
    String getDatabaseName();
}
