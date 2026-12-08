
package com.restorant_springdemo.restorant.service;

import com.restorant_springdemo.restorant.dto.CategoryDto;

import java.util.List;

/*
 CategoryService هي Interface بتحدد العمليات
 المطلوبة للتعامل مع Category.

 مفيش تنفيذ أو Business Logic هنا.
 التنفيذ الفعلي هيكون داخل CategoryServiceImpl.
*/
public interface CategoryService {

    /*
     ترجع كل Categories الموجودة
     داخل قاعدة البيانات.
    */
    List<CategoryDto> getAllCategory();

    /*
     تضيف Category واحدة جديدة.
    */
    CategoryDto saveCategory(CategoryDto categoryDto);

    /*
     تضيف List من Categories مرة واحدة.
    */
    List<CategoryDto> saveCategoryList(List<CategoryDto> categoryDtos);

    /*
     تعدّل Category واحدة موجودة.

     الـ CategoryDto لازم تحتوي على id
     عشان نعرف الـ Category المطلوبة.
    */
    CategoryDto updateCategory(CategoryDto categoryDto);

    /*
     تعدّل List من Categories.

     كل CategoryDto داخل الـ List
     لازم تحتوي على id.
    */
    List<CategoryDto> updateCategoryList(List<CategoryDto> categoryDtos);

    /*
     تحذف Category واحدة باستخدام id.

     الـ Controller هيستقبل id كـ RequestParam
     ويرسله إلى الـ Service.
    */
    void deleteCategoryById(Long id);

    /*
     تحذف List من Categories باستخدام List من ids.

     الـ Controller هيستقبل ids كـ RequestParam
     ويرسلها إلى الـ Service.
    */
    void deleteCategoryListByIds(List<Long> ids);
}
