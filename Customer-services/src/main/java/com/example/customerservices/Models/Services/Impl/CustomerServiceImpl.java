package com.example.customerservices.Models.Services.Impl;


import com.example.customerservices.Exception.InvalidCredentialsException;
import com.example.customerservices.Exception.ResourceNotFoundException;
import com.example.customerservices.Models.DTO.Req.CustomerReq;
import com.example.customerservices.Models.DTO.Req.LoginReq;
import com.example.customerservices.Models.DTO.Res.CustomerRes;
import com.example.customerservices.Models.Entities.Customer;
import com.example.customerservices.Models.Mapper.CustomerMapper;
import com.example.customerservices.Models.Respositories.CustomerRepository;
import com.example.customerservices.Models.Services.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;

@Service
@Transactional
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    // 1. Đăng ký
    @Override
    public CustomerRes register(CustomerReq req) {
        String email = req.email().trim().toLowerCase(Locale.ROOT);
        if (customerRepository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        Customer customer = customerMapper.toEntity(req);
        customer.setEmail(email);
        customer.setPassword(encodePassword(req.password()));
        return customerMapper.toResponse(customerRepository.save(customer));
    }

    // 2. Đăng nhập
    @Override
    public CustomerRes login(LoginReq req) {

        String email = req.email().trim().toLowerCase(Locale.ROOT);

        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialsException(
                        "email or password incorrect"
                ));

        if (req.password().getBytes(StandardCharsets.UTF_8).length > 72
                || !passwordEncoder.matches(
                req.password(), customer.getPassword())) {

            throw new InvalidCredentialsException(
                    "email or password incorrect"
            );
        }

        return customerMapper.toResponse(customer);
    }

    // 3. Lấy danh sách khách hàng
    @Override
    public List<CustomerRes> findAll() {
        return customerMapper.toResponseList(customerRepository.findAll());
    }
    // 4. Tìm khách hàng theo ID
    @Override
    public CustomerRes findById(Long id) {
        return customerMapper.toResponse(getCustomer(id));
    }
    // 5. Cập nhật khách hàng
    @Override
    public CustomerRes update(Long id, CustomerReq req) {
        Customer customer = getCustomer(id);
        String email = req.email().trim().toLowerCase(Locale.ROOT);
        if (customerRepository.existsByEmailAndIdNot(email, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        customer.setFullName(req.fullName());
        customer.setEmail(email);
        customer.setPassword(encodePassword(req.password()));
        return customerMapper.toResponse(customerRepository.save(customer));
    }
    // 6. Xóa khách hàng
    @Override
    public void delete(Long id) {
        customerRepository.delete(getCustomer(id));
    }
    // 7. Kiểm tra database của bài trước
    @Override
    @Transactional(readOnly = true)
    public String getDatabaseName() {
        return customerRepository.getDatabaseName();
    }
    // Tìm Entity Customer
    private Customer getCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Khách hàng với ID " + id + " không tồn tại!"));
    }
    // Băm mật khẩu
    private String encodePassword(String password) {
        if (password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password must not exceed 72 UTF-8 bytes");
        }
        return passwordEncoder.encode(password);
    }
}
