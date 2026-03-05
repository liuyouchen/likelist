package com.product.demo.Service;

import com.product.demo.Model.Product;
import com.product.demo.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){ this.productRepository = productRepository; }

    public List<Product> getProducts(){ return productRepository.findAll(); }
    public Product addProduct(Product p){ return productRepository.save(p); }
    public Product updateProduct(Product p){ return productRepository.save(p); }
    public void deleteProduct(Long no){ productRepository.deleteById(no); }
}