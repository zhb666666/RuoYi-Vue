package com.ruoyi.takeout.mapper;

import java.util.List;
import com.ruoyi.takeout.domain.TakeoutDish;

/**
 * 菜品信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
public interface TakeoutDishMapper 
{
    public TakeoutDish selectTakeoutDishById(Long id);
    public List<TakeoutDish> selectTakeoutDishList(TakeoutDish takeoutDish);
    public int insertTakeoutDish(TakeoutDish takeoutDish);
    public int updateTakeoutDish(TakeoutDish takeoutDish);
    public int deleteTakeoutDishById(Long id);
    public int deleteTakeoutDishByIds(Long[] ids);
}
