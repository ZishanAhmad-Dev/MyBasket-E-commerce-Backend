package com.MyBasket.E_commerce.Backend.MyBasket_App.service.impl;


import com.MyBasket.E_commerce.Backend.MyBasket_App.dto.PageResponse;
import com.MyBasket.E_commerce.Backend.MyBasket_App.dto.ProductDto;
import com.MyBasket.E_commerce.Backend.MyBasket_App.entity.Product;
import com.MyBasket.E_commerce.Backend.MyBasket_App.exception.ResourceNotFoundException;
import com.MyBasket.E_commerce.Backend.MyBasket_App.repository.ProductRepository;
import com.MyBasket.E_commerce.Backend.MyBasket_App.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    private final ModelMapper modelMapper;


    @Override
    public ProductDto createProduct(ProductDto productDto) {
        var product = modelMapper.map(productDto, Product.class);
        var savedProduct = productRepository.save(product);
        return modelMapper.map(savedProduct, ProductDto.class);
    }

    @Override
    public Product udpateProduct(Long productId, Product product) {
        var oldProduct = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found in db"));
        oldProduct.setTitle(product.getTitle());
        oldProduct.setDescription(product.getDescription());
        oldProduct.setShort_description(product.getShort_description());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setLive(product.isLive());
        oldProduct.setOutOfStock(product.isOutOfStock());
        oldProduct.setImage(product.getImage());
        return productRepository.save(oldProduct);

    }

    @Override
    public PageResponse<Product> getAll(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        //pagination- information
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Product> pagePrdoucts = productRepository.findAll(pageable);
        return PageResponse.of(pagePrdoucts);

//        return productRepository.findAll();
    }

    @Override
    public Product get(Long productId) {
        return productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("product not found !!"));
    }

    @Override
    public void delete(Long productId) {
        var product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("product not found !!"));
        productRepository.delete(product);
    }
}
