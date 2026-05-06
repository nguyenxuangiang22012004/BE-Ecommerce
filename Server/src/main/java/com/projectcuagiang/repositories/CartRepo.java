package com.projectcuagiang.repositories;


import com.projectcuagiang.entities.Cart;
import com.projectcuagiang.entities.User;
import com.projectcuagiang.payload.CartDto;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface CartRepo extends JpaRepository<Cart,Integer> {
   public Cart findByUser(User user);
//   public Cart findByUser_id(Integer Id);
}
