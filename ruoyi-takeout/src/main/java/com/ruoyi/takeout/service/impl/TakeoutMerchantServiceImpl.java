package com.ruoyi.takeout.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.takeout.mapper.TakeoutMerchantMapper;
import com.ruoyi.takeout.domain.TakeoutMerchant;
import com.ruoyi.takeout.service.ITakeoutMerchantService;

/**
 * 商家管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
@Service
public class TakeoutMerchantServiceImpl implements ITakeoutMerchantService 
{
    @Autowired
    private TakeoutMerchantMapper takeoutMerchantMapper;

    @Override
    public TakeoutMerchant selectTakeoutMerchantById(Long id)
    {
        return takeoutMerchantMapper.selectTakeoutMerchantById(id);
    }

    @Override
    public List<TakeoutMerchant> selectTakeoutMerchantList(TakeoutMerchant takeoutMerchant)
    {
        return takeoutMerchantMapper.selectTakeoutMerchantList(takeoutMerchant);
    }

    @Override
    public int insertTakeoutMerchant(TakeoutMerchant takeoutMerchant)
    {
        takeoutMerchant.setCreateTime(DateUtils.getNowDate());
        return takeoutMerchantMapper.insertTakeoutMerchant(takeoutMerchant);
    }

    @Override
    public int updateTakeoutMerchant(TakeoutMerchant takeoutMerchant)
    {
        takeoutMerchant.setUpdateTime(DateUtils.getNowDate());
        return takeoutMerchantMapper.updateTakeoutMerchant(takeoutMerchant);
    }

    @Override
    public int deleteTakeoutMerchantByIds(Long[] ids)
    {
        return takeoutMerchantMapper.deleteTakeoutMerchantByIds(ids);
    }

    @Override
    public int deleteTakeoutMerchantById(Long id)
    {
        return takeoutMerchantMapper.deleteTakeoutMerchantById(id);
    }
}
