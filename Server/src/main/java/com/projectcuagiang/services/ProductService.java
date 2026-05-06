package com.projectcuagiang.services;

import com.projectcuagiang.payload.ProductDto;

import java.util.List;

public interface ProductService {

    // create
    ProductDto CreateProduct(ProductDto productDto);

    // read
    ProductDto ReadProduct(Integer ProductId);

    // readAll
    List<ProductDto> ReadAllProduct();

    // delete
    void DeleteProduct(Integer productId);

    // update
    ProductDto UpdateProduct(ProductDto productDto, Integer ProductId);

}
