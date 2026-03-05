package com.product.demo.Repository;

import com.product.demo.Model.LikeList;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LikeListRepository extends JpaRepository<LikeList, Long> {
    List<LikeList> findByAccount(String account);
}