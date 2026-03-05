package com.product.demo.Model;

import jakarta.persistence.*;


@Entity
@Table(name="accounts")
public class Account {
    @Id
    private String accountNo;

    private String accountName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="userID")
    private User user;

    // Getter & Setter
    public String getAccountNo() { return accountNo; }
    public void setAccountNo(String accountNo) { this.accountNo = accountNo; }
    public String getAccountName() { return accountName; }
    public void setAccountName(String accountName) { this.accountName = accountName; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}