package com.restorant_springdemo.restorant.controller;

import com.restorant_springdemo.restorant.dto.ProductDto;
import com.restorant_springdemo.restorant.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/products")
public class ProductController {

    private ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping
    public List<ProductDto> getAllProducts() {

        return productService.getAllProducts();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/category")
    public List<ProductDto> getProductsByCategoryId(
            @RequestParam Long categoryId) {

        return productService.getProductsByCategoryId(categoryId);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/search")
    public List<ProductDto> searchProductsByKey(
            @RequestParam String key) {

        return productService.searchProductsByKey(key);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ProductDto saveProduct(
            @Valid @RequestBody ProductDto productDto) {

        return productService.saveProduct(productDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/list")
    public List<ProductDto> saveProductList(
            @RequestBody List<@Valid ProductDto> productDtos) {

        return productService.saveProductList(productDtos);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping
    public ProductDto updateProduct(
            @Valid @RequestBody ProductDto productDto) {

        return productService.updateProduct(productDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/list")
    public List<ProductDto> updateProductList(
            @RequestBody List<@Valid ProductDto> productDtos) {

        return productService.updateProductList(productDtos);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping
    public void deleteProductById(@RequestParam Long id) {

        productService.deleteProductById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/list")
    public void deleteProductListByIds(
            @RequestParam List<Long> ids) {

        productService.deleteProductListByIds(ids);
    }
}