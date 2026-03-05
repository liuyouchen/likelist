package com.product.demo.Service;

import com.product.demo.Model.Account;
import com.product.demo.Model.User;
import com.product.demo.Repository.AccountRepository;
import com.product.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final AccountRepository accountRepository;

    public UserService(UserRepository userRepository, AccountRepository accountRepository){
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
    }

    public boolean registerUser(String userID, String userName, String email, String password) {
        if(userRepository.existsById(userID)) return false;
        User u = new User();
        u.setUserID(userID);
        u.setUserName(userName);
        u.setEmail(email);
        u.setPassword(password);
        userRepository.save(u);
        return true;
    }

    public User login(String userID, String password){
        User u = userRepository.findById(userID).orElse(null);
        if(u != null && u.getPassword().equals(password)) return u;
        return null;
    }

    @Transactional
    public boolean addAccount(String userID, String accountNo, String accountName){
        User user = userRepository.findById(userID).orElse(null);
        if(user == null || accountRepository.existsById(accountNo)) return false;
        Account acc = new Account();
        acc.setAccountNo(accountNo);
        acc.setAccountName(accountName);
        acc.setUser(user);
        accountRepository.save(acc);
        return true;
    }
}