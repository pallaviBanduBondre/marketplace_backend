package com.web.ecommerce_backend.product.service;

import com.web.ecommerce_backend.product.dto.ProductCreateRequestDto;
import com.web.ecommerce_backend.product.dto.ProductResponseDto;
import com.web.ecommerce_backend.product.dto.ProductUpdateRequestDto;
import org.springframework.data.domain.Page;

import java.util.List;


public interface ProductService {

     ProductResponseDto createProduct(ProductCreateRequestDto requestDto,Long sellerId);
     ProductResponseDto getProductById(Long productId);
     Page<ProductResponseDto> getAllProducts(int page, int size);

     ProductResponseDto updateProduct(Long productId, ProductUpdateRequestDto updateRequestDto, Long sellerId);

     void deleteProduct(Long productId, Long sellerId);
}
