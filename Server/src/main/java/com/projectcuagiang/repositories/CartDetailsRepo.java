package com.projectcuagiang.repositories;

import com.projectcuagiang.entities.Cart;
import com.projectcuagiang.entities.CartDetalis;
import com.projectcuagiang.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartDetailsRepo extends JpaRepository<CartDetalis,Integer> {
    public void deleteByProductsAndCart(Product product, Cart cart);
    public CartDetalis findByProductsAndCart(Product product, Cart cart);
}
