package com.example.customerservices.Models.Respositories;

import com.example.customerservices.Models.Entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    @Query(value = "SELECT CAST(current_database() AS text)",
            nativeQuery = true)
    String getDatabaseName();
}
