package com.product.demo.Model;

import jakarta.persistence.*;

@Entity
@Table(name="likelist")
public class LikeList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sn;

    private String account;
    private int purchaseQuantity;
    private double totalFee;
    private double totalAmount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="productNo")
    private Product product;

    // Getter & Setter
    public Long getSn() { return sn; }
    public void setSn(Long sn) { this.sn = sn; }
    public String getAccount() { return account; }
    public void setAccount(String account) { this.account = account; }
    public int getPurchaseQuantity() { return purchaseQuantity; }
    public void setPurchaseQuantity(int purchaseQuantity) { this.purchaseQuantity = purchaseQuantity; }
    public double getTotalFee() { return totalFee; }
    public void setTotalFee(double totalFee) { this.totalFee = totalFee; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
}