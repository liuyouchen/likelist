package com.product.demo.Controller;

import com.product.demo.Model.Product;
import com.product.demo.Service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:8080")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService){ this.productService = productService; }

    @GetMapping
    public List<Product> getProducts(){ return productService.getProducts(); }

    @PostMapping
    public Product addProduct(@RequestBody Product product){ return productService.addProduct(product); }

    @PutMapping
    public Product updateProduct(@RequestBody Product product){ return productService.updateProduct(product); }

    @DeleteMapping("/{no}")
    public void deleteProduct(@PathVariable Long no){ productService.deleteProduct(no); }
}