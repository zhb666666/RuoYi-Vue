package com.ruoyi.takeout.mapper;

import java.util.List;
import com.ruoyi.takeout.domain.Category;

/**
 * 菜品分类Mapper接口
 * 
 * @author ruoyi
 */
public interface CategoryMapper 
{
    public Category selectCategoryById(Long categoryId);
    public List<Category> selectCategoryList(Category category);
    public int insertCategory(Category category);
    public int updateCategory(Category category);
    public int deleteCategoryById(Long categoryId);
    public int deleteCategoryByIds(Long[] categoryIds);
}
