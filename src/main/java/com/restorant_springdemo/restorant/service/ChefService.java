
package com.restorant_springdemo.restorant.service;

import com.restorant_springdemo.restorant.dto.ChefDto;

import java.util.List;

public interface ChefService {

    /*
     ترجع كل الـ Chefs الموجودة
     داخل قاعدة البيانات.
    */
    List<ChefDto> getAllChef();

    /*
     ترجع Chef واحدة باستخدام id.
    */
    ChefDto getChefById(Long id);

    /*
     تضيف Chef واحدة جديدة.
    */
    ChefDto saveChef(ChefDto chefDto);

    /*
     تعدّل Chef واحدة موجودة.

     ChefDto لازم تحتوي على id.
    */
    ChefDto updateChef(ChefDto chefDto);

    /*
     تحذف Chef واحدة باستخدام id.
    */
    void deleteChefById(Long id);
}
