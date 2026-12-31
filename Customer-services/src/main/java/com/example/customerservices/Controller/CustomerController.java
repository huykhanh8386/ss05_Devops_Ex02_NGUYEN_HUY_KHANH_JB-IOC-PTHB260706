package com.example.customerservices.Controller;

import com.example.customerservices.Models.DTO.Req.CustomerReq;
import com.example.customerservices.Models.DTO.Req.LoginReq;
import com.example.customerservices.Models.DTO.Res.CustomerRes;
import com.example.customerservices.Models.Services.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;
    // POST: Đăng ký
    @PostMapping("/register")
    public ResponseEntity<CustomerRes> register(@Valid @RequestBody CustomerReq req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(customerService.register(req));
    }
    // PUT: Đăng nhập
    @PutMapping("/login")
    public ResponseEntity<CustomerRes> login(@Valid @RequestBody LoginReq req) {
        return ResponseEntity.ok(customerService.login(req));
    }

    // GET: Lấy danh sách khách hàng
    @GetMapping
    public ResponseEntity<List<CustomerRes>> findAll() {
        return ResponseEntity.ok(customerService.findAll());
    }
    // GET: Tìm khách hàng theo ID
    @GetMapping("/{id}")
    public ResponseEntity<CustomerRes> findById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(customerService.findById(id));
    }

    // PUT: Cập nhật khách hàng
    @PutMapping("/{id}")
    public ResponseEntity<CustomerRes> update(@PathVariable("id") Long id, @Valid @RequestBody CustomerReq req) {
        return ResponseEntity.ok(customerService.update(id, req));
    }

    // DELETE: Xóa khách hàng
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        customerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
