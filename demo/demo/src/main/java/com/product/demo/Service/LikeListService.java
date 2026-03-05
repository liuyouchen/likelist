package com.product.demo.Service;

import com.product.demo.Model.LikeList;
import com.product.demo.Model.Product;
import com.product.demo.Model.User;
import com.product.demo.Repository.LikeListRepository;
import com.product.demo.Repository.ProductRepository;
import com.product.demo.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LikeListService {

    private final LikeListRepository likeListRepository;
    private final ProductRepository productRepository;

    public LikeListService(LikeListRepository likeListRepository, ProductRepository productRepository){
        this.likeListRepository = likeListRepository;
        this.productRepository = productRepository;
    }

    public List<LikeList> getLikes(String account){ return likeListRepository.findByAccount(account); }

    @Transactional
    public LikeList addLike(String account, Long productNo, int quantity){
        Product product = productRepository.findById(productNo).orElseThrow();
        LikeList like = new LikeList();
        like.setAccount(account);
        like.setProduct(product);
        like.setPurchaseQuantity(quantity);
        double fee = product.getPrice() * quantity * product.getFeeRate();
        like.setTotalFee(fee);
        like.setTotalAmount(product.getPrice() * quantity + fee);
        return likeListRepository.save(like);
    }

    @Transactional
    public void removeLike(Long sn){ likeListRepository.deleteById(sn); }
}