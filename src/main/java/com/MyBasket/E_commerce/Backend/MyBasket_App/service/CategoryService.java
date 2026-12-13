package com.MyBasket.E_commerce.Backend.MyBasket_App.service;



import com.MyBasket.E_commerce.Backend.MyBasket_App.dto.CategoryDto;

import java.util.List;

public interface CategoryService {

    CategoryDto create(CategoryDto categoryDto);

    List<CategoryDto> getAll();

    CategoryDto get(Long categoryId);

    CategoryDto update(Long categoryId, CategoryDto categoryDto);

    void delete(Long categoryId);
}
