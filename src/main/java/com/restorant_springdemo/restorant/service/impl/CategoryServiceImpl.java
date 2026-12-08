
package com.restorant_springdemo.restorant.service.impl;

import com.restorant_springdemo.restorant.dto.CategoryDto;
import com.restorant_springdemo.restorant.exception.SystemException;
import com.restorant_springdemo.restorant.mapper.CategoryMapper;
import com.restorant_springdemo.restorant.model.Category;
import com.restorant_springdemo.restorant.repo.CategoryRepo;
import com.restorant_springdemo.restorant.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class CategoryServiceImpl implements CategoryService {

    private CategoryMapper categoryMapper;
    private CategoryRepo categoryRepo;

    @Autowired
    public CategoryServiceImpl(CategoryMapper categoryMapper,
                               CategoryRepo categoryRepo) {
        this.categoryMapper = categoryMapper;
        this.categoryRepo = categoryRepo;
    }

    @Override
    public List<CategoryDto> getAllCategory() {

        return categoryMapper.toDtoList(categoryRepo.findAllByOrderByNameAsc());
    }

    @Override
    public CategoryDto saveCategory(CategoryDto categoryDto) {

        if (Objects.nonNull(categoryDto.getId())) {
            throw new SystemException("category.id.mustBeNull");
        }

        if (categoryRepo.existsByNameIgnoreCase(categoryDto.getName())) {
            throw new SystemException("category.name.exists");
        }

        Category category = categoryMapper.toEntity(categoryDto);

        Category savedCategory = categoryRepo.save(category);

        return toDto(savedCategory);
    }

    @Override
    @Transactional
    public List<CategoryDto> saveCategoryList(List<CategoryDto> categoryDtos) {

        if (Objects.isNull(categoryDtos) || categoryDtos.isEmpty()) {
            throw new SystemException("category.list.notEmpty");
        }

        List<CategoryDto> savedCategories = new ArrayList<>();

        for (CategoryDto categoryDto : categoryDtos) {

            CategoryDto savedCategory = saveCategory(categoryDto);

            savedCategories.add(savedCategory);
        }

        return savedCategories;
    }

    @Override
    @Transactional
    public CategoryDto updateCategory(CategoryDto categoryDto) {

        if (Objects.isNull(categoryDto.getId())) {
            throw new SystemException("category.id.notNull");
        }

        Category category = categoryRepo.findById(categoryDto.getId())
                .orElseThrow(() ->
                        new SystemException("category.notFound")
                );

        if (categoryRepo.existsByNameIgnoreCaseAndIdNot(
                categoryDto.getName(),
                categoryDto.getId())) {

            throw new SystemException("category.name.exists");
        }

        category.setName(categoryDto.getName());
        category.setLogo(categoryDto.getLogo());
        category.setFlag(categoryDto.getFlag());

        Category updatedCategory = categoryRepo.save(category);

        return toDto(updatedCategory);
    }

    @Override
    @Transactional
    public List<CategoryDto> updateCategoryList(List<CategoryDto> categoryDtos) {

        if (Objects.isNull(categoryDtos) || categoryDtos.isEmpty()) {
            throw new SystemException("category.list.notEmpty");
        }

        List<CategoryDto> updatedCategories = new ArrayList<>();

        for (CategoryDto categoryDto : categoryDtos) {

            CategoryDto updatedCategory = updateCategory(categoryDto);

            updatedCategories.add(updatedCategory);
        }

        return updatedCategories;
    }

    @Override
    @Transactional
    public void deleteCategoryById(Long id) {

        if (Objects.isNull(id)) {
            throw new SystemException("category.id.notNull");
        }

        Category category = categoryRepo.findById(id)
                .orElseThrow(() ->
                        new SystemException("category.notFound")
                );

        /*
         لو Category مرتبطة بمنتجات،
         نمنع حذفها.
        */
        if (category.getProducts() != null
                && !category.getProducts().isEmpty()) {

            throw new SystemException("category.hasProducts");
        }

        categoryRepo.delete(category);
    }

    @Override
    @Transactional
    public void deleteCategoryListByIds(List<Long> ids) {

        if (Objects.isNull(ids) || ids.isEmpty()) {
            throw new SystemException("category.ids.notEmpty");
        }

        for (Long id : ids) {

            deleteCategoryById(id);
        }
    }

    public CategoryDto toDto(Category category) {

        return categoryMapper.toDto(category);
    }
}
