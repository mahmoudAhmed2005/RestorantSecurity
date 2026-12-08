
package com.restorant_springdemo.restorant.service.impl;

import com.restorant_springdemo.restorant.dto.ProductDto;
import com.restorant_springdemo.restorant.exception.SystemException;
import com.restorant_springdemo.restorant.mapper.ProductMapper;
import com.restorant_springdemo.restorant.model.Category;
import com.restorant_springdemo.restorant.model.Product;
import com.restorant_springdemo.restorant.repo.CategoryRepo;
import com.restorant_springdemo.restorant.repo.ProductRepo;
import com.restorant_springdemo.restorant.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class ProductServiceImpl implements ProductService {

    private ProductMapper productMapper;
    private ProductRepo productRepo;
    private CategoryRepo categoryRepo;

    @Autowired
    public ProductServiceImpl(ProductMapper productMapper,
                              ProductRepo productRepo,
                              CategoryRepo categoryRepo) {
        this.productMapper = productMapper;
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
    }

    @Override
    public List<ProductDto> getAllProducts() {

        return productMapper.toDtoList(productRepo.findAllByOrderByIdAsc());
    }

    @Override
    public List<ProductDto> getProductsByCategoryId(Long categoryId) {

        if (Objects.isNull(categoryId)) {
            throw new SystemException("category.id.notNull");
        }

        if (!categoryRepo.existsById(categoryId)) {
            throw new SystemException("category.notFound");
        }

        List<Product> products = productRepo.findAllByCategory_IdOrderByIdAsc(categoryId);

        if (products.isEmpty()) {
            throw new SystemException("product.notFound");
        }

        return productMapper.toDtoList(products);
    }

    @Override
    public List<ProductDto> searchProductsByKey(String key) {

        if (Objects.isNull(key) || key.isBlank()) {
            throw new SystemException("product.searchKey.notBlank");
        }

        String searchKey = key.trim();

        List<Product> products =
                productRepo.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCaseOrderByIdAsc(
                        searchKey,
                        searchKey
                );

        if (products.isEmpty()) {
            throw new SystemException("product.notFound");
        }

        return productMapper.toDtoList(products);
    }

    @Override
    public ProductDto saveProduct(ProductDto productDto) {

        if (Objects.nonNull(productDto.getId())) {
            throw new SystemException("product.id.mustBeNull");
        }

        if (productRepo.existsByNameIgnoreCase(productDto.getName())) {
            throw new SystemException("product.name.exists");
        }

        if (Objects.isNull(productDto.getCategoryId())) {
            throw new SystemException("category.id.notNull");
        }

        Category category = categoryRepo.findById(productDto.getCategoryId())
                .orElseThrow(() ->
                        new SystemException("category.notFound")
                );

        Product product = productMapper.toEntity(productDto);

        product.setCategory(category);

        Product savedProduct = productRepo.save(product);

        return toDto(savedProduct);
    }

    @Override
    @Transactional
    public List<ProductDto> saveProductList(List<ProductDto> productDtos) {

        if (Objects.isNull(productDtos) || productDtos.isEmpty()) {
            throw new SystemException("product.list.notEmpty");
        }

        List<ProductDto> savedProducts = new ArrayList<>();

        for (ProductDto productDto : productDtos) {

            ProductDto savedProduct = saveProduct(productDto);

            savedProducts.add(savedProduct);
        }

        return savedProducts;
    }

    @Override
    @Transactional
    public ProductDto updateProduct(ProductDto productDto) {

        if (Objects.isNull(productDto.getId())) {
            throw new SystemException("product.id.notNull");
        }

        Product product = productRepo.findById(productDto.getId())
                .orElseThrow(() ->
                        new SystemException("product.notFound")
                );

        if (productRepo.existsByNameIgnoreCaseAndIdNot(
                productDto.getName(),
                productDto.getId())) {

            throw new SystemException("product.name.exists");
        }

        if (Objects.isNull(productDto.getCategoryId())) {
            throw new SystemException("category.id.notNull");
        }

        Category category = categoryRepo.findById(productDto.getCategoryId())
                .orElseThrow(() ->
                        new SystemException("category.notFound")
                );

        product.setName(productDto.getName());
        product.setImage_path(productDto.getImagePath());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setCategory(category);

        Product updatedProduct = productRepo.save(product);

        return toDto(updatedProduct);
    }

    @Override
    @Transactional
    public List<ProductDto> updateProductList(List<ProductDto> productDtos) {

        if (Objects.isNull(productDtos) || productDtos.isEmpty()) {
            throw new SystemException("product.list.notEmpty");
        }

        List<ProductDto> updatedProducts = new ArrayList<>();

        for (ProductDto productDto : productDtos) {

            ProductDto updatedProduct = updateProduct(productDto);

            updatedProducts.add(updatedProduct);
        }

        return updatedProducts;
    }

    @Override
    public void deleteProductById(Long id) {

        if (Objects.isNull(id)) {
            throw new SystemException("product.id.notNull");
        }

        Product product = productRepo.findById(id)
                .orElseThrow(() ->
                        new SystemException("product.notFound")
                );

        /*
         حذف Product لا يحذف Category؛
         لأننا لم نستخدم Cascade Remove.
        */
        productRepo.delete(product);
    }

    @Override
    @Transactional
    public void deleteProductListByIds(List<Long> ids) {

        if (Objects.isNull(ids) || ids.isEmpty()) {
            throw new SystemException("product.ids.notEmpty");
        }

        for (Long id : ids) {

            deleteProductById(id);
        }
    }

    public ProductDto toDto(Product product) {

        return productMapper.toDto(product);
    }
}
