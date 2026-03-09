package com.ruoyi.takeout.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.annotation.DataScope;
import com.ruoyi.takeout.mapper.DishMapper;
import com.ruoyi.takeout.domain.Dish;
import com.ruoyi.takeout.service.IDishService;

@Service
public class DishServiceImpl implements IDishService 
{
    @Autowired
    private DishMapper dishMapper;

    @Override
    public Dish selectDishById(Long dishId)
    {
        return dishMapper.selectDishById(dishId);
    }

    @Override
    @DataScope(merchantAlias = "takeout_dish")
    public List<Dish> selectDishList(Dish dish)
    {
        return dishMapper.selectDishList(dish);
    }

    @Override
    public int insertDish(Dish dish)
    {
        dish.setCreateTime(DateUtils.getNowDate());
        if (dish.getMerchantId() == null) {
            dish.setMerchantId(com.ruoyi.common.utils.SecurityUtils.getLoginUser().getUser().getMerchantId());
        }
        return dishMapper.insertDish(dish);
    }

    @Override
    public int updateDish(Dish dish)
    {
        dish.setUpdateTime(DateUtils.getNowDate());
        return dishMapper.updateDish(dish);
    }

    @Override
    public int deleteDishByIds(Long[] dishIds)
    {
        return dishMapper.deleteDishByIds(dishIds);
    }

    @Override
    public int deleteDishById(Long dishId)
    {
        return dishMapper.deleteDishById(dishId);
    }
}
