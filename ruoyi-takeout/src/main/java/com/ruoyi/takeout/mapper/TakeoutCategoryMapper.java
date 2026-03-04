package com.ruoyi.takeout.mapper;

import java.util.List;
import com.ruoyi.takeout.domain.TakeoutCategory;

/**
 * 菜品分类Mapper接口
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
public interface TakeoutCategoryMapper 
{
    public TakeoutCategory selectTakeoutCategoryById(Long id);
    public List<TakeoutCategory> selectTakeoutCategoryList(TakeoutCategory takeoutCategory);
    public int insertTakeoutCategory(TakeoutCategory takeoutCategory);
    public int updateTakeoutCategory(TakeoutCategory takeoutCategory);
    public int deleteTakeoutCategoryById(Long id);
    public int deleteTakeoutCategoryByIds(Long[] ids);
}
