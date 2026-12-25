package com.web.ecommerce_backend.product.controller;

import com.web.ecommerce_backend.product.dto.ProductCreateRequestDto;
import com.web.ecommerce_backend.product.dto.ProductResponseDto;
import com.web.ecommerce_backend.product.dto.ProductUpdateRequestDto;
import com.web.ecommerce_backend.product.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/products")

public class ProductController {

    private final ProductService productService;

   public ProductController(ProductService productService){
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponseDto> createProduct(
            @Valid @RequestBody ProductCreateRequestDto productCreateRequestDto, Authentication authentication){

       Long sellerId = (Long) authentication.getPrincipal();
       ProductResponseDto responseDto = productService.createProduct(productCreateRequestDto,sellerId);
       return ResponseEntity.status(HttpStatus.CREATED)
               .body(responseDto);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Long productId){
       ProductResponseDto responseDto = productService.getProductById(productId);
       return ResponseEntity.status(HttpStatus.OK)
               .body(responseDto);
    }

    @GetMapping
    public ResponseEntity<Page<ProductResponseDto>> getAllProducts(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "10") int size){
       Page<ProductResponseDto> productPage = productService.getAllProducts(page, size);
         return ResponseEntity.status(HttpStatus.OK)
                 .body(productPage);
    }

    @PatchMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> updateProduct(@PathVariable  Long productId,
                                                            @Valid @RequestBody ProductUpdateRequestDto updateRequestDto, Authentication authentication){
       Long sellerId = (Long) authentication.getPrincipal();
       ProductResponseDto updateProduct = productService.updateProduct(productId,updateRequestDto,sellerId);
       return ResponseEntity.status(HttpStatus.OK)
               .body(updateProduct);
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId, Authentication authentication){
       Long sellerId = (Long) authentication.getPrincipal();
       productService.deleteProduct(productId,sellerId);
       return ResponseEntity.noContent().build();
    }

}
