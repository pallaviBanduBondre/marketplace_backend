package com.web.ecommerce_backend.product.service;

import com.web.ecommerce_backend.product.dto.ProductCreateRequestDto;
import com.web.ecommerce_backend.product.dto.ProductResponseDto;
import com.web.ecommerce_backend.product.dto.ProductUpdateRequestDto;
import com.web.ecommerce_backend.product.entity.ProductEntity;
import com.web.ecommerce_backend.product.enums.ProductStatus;
import com.web.ecommerce_backend.product.repository.ProductRepository;

import com.web.ecommerce_backend.user.entity.User;
import com.web.ecommerce_backend.user.enums.Role;
import com.web.ecommerce_backend.user.enums.UserStatus;
import com.web.ecommerce_backend.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    // ================= CREATE PRODUCT =================

    @Override
    @Transactional
    public ProductResponseDto createProduct(
            ProductCreateRequestDto requestDto,
            Long sellerId) {

        User seller = userRepository.findById(sellerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Seller not found")
                );

        if (seller.getRole() != Role.SELLER) {
            throw new IllegalStateException(
                    "Only sellers can create products"
            );
        }

        if (seller.getStatus() != UserStatus.ACTIVE) {
            throw new IllegalStateException(
                    "Seller account must be ACTIVE"
            );
        }

        ProductEntity product = new ProductEntity();

        product.setName(requestDto.name());
        product.setDescription(requestDto.description());
        product.setPrice(requestDto.price());
        product.setStockQuantity(requestDto.stockQuantity());
        product.setSeller(seller);
        product.setStatus(ProductStatus.ACTIVE);

        ProductEntity savedProduct = productRepository.save(product);

        return toResponseDto(savedProduct);
    }

    // ================= GET PRODUCT BY ID =================

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDto getProductById(Long productId) {

        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found")
                );

        if (product.getStatus() != ProductStatus.ACTIVE) {
            throw new IllegalArgumentException(
                    "Product is not available"
            );
        }

        return toResponseDto(product);
    }

    // ================= GET ALL PRODUCTS =================

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> getAllProducts(int page, int size) {

        if (page < 0) {
            throw new IllegalArgumentException(
                    "Page number must be zero or greater"
            );
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page size must be between 1 and 100"
            );
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        Page<ProductEntity> products =
                productRepository.findByStatus(
                        ProductStatus.ACTIVE,
                        pageable
                );

        return products.map(this::toResponseDto);
    }

    // ================= UPDATE PRODUCT =================

    @Override
    @Transactional
    public ProductResponseDto updateProduct(
            Long productId,
            ProductUpdateRequestDto updateRequestDto,
            Long sellerId) {

        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found")
                );

        // Verify product ownership
        if (!sellerId.equals(product.getSeller().getId())) {
            throw new IllegalStateException(
                    "You are not allowed to update this product"
            );
        }

        // Prevent updates to deleted products
        if (product.getStatus() == ProductStatus.DELETED) {
            throw new IllegalStateException(
                    "Deleted products cannot be updated"
            );
        }

        // Partial updates
        if (updateRequestDto.name() != null) {
            product.setName(updateRequestDto.name());
        }

        if (updateRequestDto.description() != null) {
            product.setDescription(updateRequestDto.description());
        }

        if (updateRequestDto.price() != null) {
            product.setPrice(updateRequestDto.price());
        }

        if (updateRequestDto.stockQuantity() != null) {
            product.setStockQuantity(updateRequestDto.stockQuantity());
        }

        // Hibernate dirty checking persists changes
        return toResponseDto(product);
    }

    // ================= DELETE PRODUCT =================

    @Override
    @Transactional
    public void deleteProduct(Long productId, Long sellerId) {

        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found")
                );

        // Verify product ownership
        if (!sellerId.equals(product.getSeller().getId())) {
            throw new IllegalStateException(
                    "You are not allowed to delete this product"
            );
        }

        // Prevent repeated deletion
        if (product.getStatus() == ProductStatus.DELETED) {
            throw new IllegalStateException(
                    "Product is already deleted"
            );
        }

        // Soft deletion
        product.setStatus(ProductStatus.DELETED);
    }

    // ================= ENTITY TO DTO MAPPING =================

    private ProductResponseDto toResponseDto(ProductEntity product) {

        return new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStockQuantity(),
                product.getStatus(),
                product.getSeller().getId(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }
}