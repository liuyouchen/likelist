package com.product.demo.config;

import com.product.demo.Model.Account;
import com.product.demo.Model.Product;
import com.product.demo.Model.User;
import com.product.demo.Repository.AccountRepository;
import com.product.demo.Repository.ProductRepository;
import com.product.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {

        // ------------------ User ------------------
        String testUserID = "A123456789";

        if (!userRepository.existsById(testUserID)) {
            User user = new User();
            user.setUserID(testUserID);
            user.setUserName("王小明");
            user.setEmail("test@email.com");
            user.setPassword("123456");
            userRepository.save(user);
            System.out.println("測試資料 User 已建立: " + testUserID);

            // 新增多個帳號給同一個 User
            Account acc1 = new Account();
            acc1.setAccountNo("1111999666");
            acc1.setAccountName("主要帳號");
            acc1.setUser(user);

            Account acc2 = new Account();
            acc2.setAccountNo("1111999667");
            acc2.setAccountName("備用帳號");
            acc2.setUser(user);

            accountRepository.save(acc1);
            accountRepository.save(acc2);
            System.out.println("測試帳號已建立: 1111999666, 1111999667");

        } else {
            System.out.println("測試資料 User 已存在: " + testUserID);
        }

        // ------------------ Product ------------------
        if (productRepository.count() == 0) {
            Product p1 = new Product();
            p1.setProductName("股票A");
            p1.setPrice(100.0);
            p1.setFeeRate(0.01);

            Product p2 = new Product();
            p2.setProductName("基金B");
            p2.setPrice(200.0);
            p2.setFeeRate(0.005);

            Product p3 = new Product();
            p3.setProductName("信託C");
            p3.setPrice(300.0);
            p3.setFeeRate(0.005);

            productRepository.save(p1);
            productRepository.save(p2);
            productRepository.save(p3);

            System.out.println("測試資料 Product 已建立: 股票A, 基金B, 信託C");
        } else {
            System.out.println("Product 已有資料，不再建立測試資料");
        }
    }
}