package com.ruoyi.takeout.mapper;

import java.util.List;
import com.ruoyi.takeout.domain.Dish;

public interface DishMapper 
{
    public Dish selectDishById(Long dishId);
    public List<Dish> selectDishList(Dish dish);
    public int insertDish(Dish dish);
    public int updateDish(Dish dish);
    public int deleteDishById(Long dishId);
    public int deleteDishByIds(Long[] dishIds);
}
