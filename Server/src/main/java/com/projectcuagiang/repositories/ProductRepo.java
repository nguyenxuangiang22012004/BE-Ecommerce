package com.projectcuagiang.repositories;

import com.projectcuagiang.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product,Integer> {
}
