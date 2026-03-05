package com.product.demo.Repository;

import com.product.demo.Model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AccountRepository extends JpaRepository<Account, String> {
    List<Account> findByUserUserID(String userID);
}