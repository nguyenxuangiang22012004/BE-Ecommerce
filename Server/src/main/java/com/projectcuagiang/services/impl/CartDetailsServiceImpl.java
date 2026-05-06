package com.projectcuagiang.services.impl;

import com.projectcuagiang.payload.CartDetailDto;
import com.projectcuagiang.payload.CartHelp;
import com.projectcuagiang.repositories.CartDetailsRepo;
import com.projectcuagiang.repositories.CartRepo;
import com.projectcuagiang.repositories.UserRepo;
import com.projectcuagiang.services.CartDetailsService;
import org.springframework.beans.factory.annotation.Autowired;

public class CartDetailsServiceImpl implements CartDetailsService{

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private CartRepo cartRepo;




    @Override
    public CartDetailDto addProduct(CartHelp cartHelp) {
        int productId=cartHelp.getProductId();
        int quantity= cartHelp.getQuantity();
        String userEmail= cartHelp.getUserEmail();




        //get user





        return null;
    }
}
