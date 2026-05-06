package com.projectcuagiang.services;

import com.projectcuagiang.payload.CartDetailDto;
import com.projectcuagiang.payload.CartHelp;
import org.springframework.stereotype.Service;

@Service
public interface CartDetailsService {

    // add product
    public CartDetailDto addProduct(CartHelp cartHelp);
}
