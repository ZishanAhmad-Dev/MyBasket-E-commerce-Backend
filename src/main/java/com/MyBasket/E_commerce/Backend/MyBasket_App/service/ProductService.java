package com.MyBasket.E_commerce.Backend.MyBasket_App.service;


import com.MyBasket.E_commerce.Backend.MyBasket_App.dto.PageResponse;
import com.MyBasket.E_commerce.Backend.MyBasket_App.dto.ProductDto;
import com.MyBasket.E_commerce.Backend.MyBasket_App.entity.Product;

public interface ProductService {



    ProductDto createProduct(ProductDto product);
    //update the product
    Product udpateProduct(Long productId, Product product);

    PageResponse<Product> getAll(int page, int size, String sortBy, String sortDir);
    Product get(Long productId);

    void delete(Long productId);
}
