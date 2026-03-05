package com.product.demo.Repository;

import com.product.demo.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
    User findByUserIDAndPassword(String userID, String password);
}