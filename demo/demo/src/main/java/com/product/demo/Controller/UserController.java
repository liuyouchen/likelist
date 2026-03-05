package com.product.demo.Controller;

import com.product.demo.Model.Account;
import com.product.demo.Model.User;
import com.product.demo.Repository.AccountRepository;
import com.product.demo.Service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "http://localhost:8080")
public class UserController {
    private final UserService userService;
    private final AccountRepository accountRepository;

    public UserController(UserService userService, AccountRepository accountRepository){
        this.userService = userService;
        this.accountRepository = accountRepository;
    }

    @PostMapping("/register")
    public String register(@RequestBody Map<String,String> req){
        boolean ok = userService.registerUser(req.get("userID"), req.get("userName"), req.get("email"), req.get("password"));
        return ok ? "註冊成功" : "UserID 已存在";
    }

    @PostMapping("/login")
    public Map<String,Object> login(@RequestBody Map<String,String> req){
        User u = userService.login(req.get("userID"), req.get("password"));
        if(u == null) throw new RuntimeException("登入失敗");

        List<Account> accounts = accountRepository.findByUserUserID(u.getUserID());
        List<String> accList = accounts.stream().map(Account::getAccountNo).toList();

        Map<String,Object> res = new HashMap<>();
        res.put("userID", u.getUserID());
        res.put("userName", u.getUserName());
        res.put("accounts", accList);
        return res;
    }

    @PostMapping("/account")
    public String addAccount(@RequestBody Map<String,String> req){
        boolean ok = userService.addAccount(req.get("userID"), req.get("accountNo"), req.get("accountName"));
        return ok ? "新增帳號成功" : "帳號已存在或 UserID 不存在";
    }
}