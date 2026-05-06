package com.projectcuagiang.services;

import com.projectcuagiang.entities.Cart;
import com.projectcuagiang.payload.CartDto;
import com.projectcuagiang.payload.CartHelp;
import com.projectcuagiang.payload.UserDto;

public interface CartService {

    // Create
    CartDto CreateCart(CartHelp cartHelp);

    // add Product To Cart
    CartDto addProductToCart(CartHelp cartHelp);

    // Get
    CartDto GetCart(String userEmail);

    // delete product

    void RemoveById(Integer ProductId, String userEmail);

    // delete

}
