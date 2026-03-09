package com.ruoyi.takeout.service;

import java.util.List;
import com.ruoyi.takeout.domain.Dish;

public interface IDishService 
{
    public Dish selectDishById(Long dishId);
    public List<Dish> selectDishList(Dish dish);
    public int insertDish(Dish dish);
    public int updateDish(Dish dish);
    public int deleteDishByIds(Long[] dishIds);
    public int deleteDishById(Long dishId);
}
