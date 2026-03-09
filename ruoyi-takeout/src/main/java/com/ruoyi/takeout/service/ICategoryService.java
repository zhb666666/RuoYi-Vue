package com.ruoyi.takeout.service;

import java.util.List;
import com.ruoyi.takeout.domain.Category;

public interface ICategoryService 
{
    public Category selectCategoryById(Long categoryId);
    public List<Category> selectCategoryList(Category category);
    public int insertCategory(Category category);
    public int updateCategory(Category category);
    public int deleteCategoryByIds(Long[] categoryIds);
    public int deleteCategoryById(Long categoryId);
}
