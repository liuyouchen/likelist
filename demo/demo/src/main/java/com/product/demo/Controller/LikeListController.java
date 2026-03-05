package com.product.demo.Controller;

import com.product.demo.Model.LikeList;
import com.product.demo.Service.LikeListService;
import com.product.demo.Service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/likes")
@CrossOrigin(origins = "http://localhost:8080")
public class LikeListController {

    private final LikeListService likeListService;

    public LikeListController(LikeListService likeListService){ this.likeListService = likeListService; }

    @GetMapping
    public List<LikeList> getLikes(@RequestParam String account){
        return likeListService.getLikes(account);
    }

    @PostMapping
    public LikeList addLike(@RequestBody LikeRequest req){ return likeListService.addLike(req.account(), req.productNo(), req.quantity()); }

    @DeleteMapping("/{sn}")
    public void removeLike(@PathVariable Long sn){ likeListService.removeLike(sn); }

    public static record LikeRequest(String account, Long productNo, int quantity){}
}