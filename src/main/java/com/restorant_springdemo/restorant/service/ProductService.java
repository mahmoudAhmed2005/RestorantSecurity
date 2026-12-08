
package com.restorant_springdemo.restorant.service;

import com.restorant_springdemo.restorant.dto.ProductDto;

import java.util.List;

public interface ProductService {

    List<ProductDto> getAllProducts();

    List<ProductDto> getProductsByCategoryId(Long categoryId);

    /*
     تبحث عن المنتجات باستخدام كلمة موجودة
     في اسم المنتج أو وصف المنتج.
    */
    List<ProductDto> searchProductsByKey(String key);

    /*
     تضيف Product واحدة جديدة.
    */
    ProductDto saveProduct(ProductDto productDto);

    /*
     تضيف List من Products.
    */
    List<ProductDto> saveProductList(List<ProductDto> productDtos);

    /*
     تعدّل Product واحدة موجودة.
    */
    ProductDto updateProduct(ProductDto productDto);

    /*
     تعدّل List من Products.
    */
    List<ProductDto> updateProductList(List<ProductDto> productDtos);

    /*
     تحذف Product واحدة باستخدام id.

     الـ Controller هيستقبل id كـ RequestParam.
    */
    void deleteProductById(Long id);

    /*
     تحذف List من Products باستخدام ids.

     الـ Controller هيستقبل الـ ids كـ RequestParam.
    */
    void deleteProductListByIds(List<Long> ids);
}
