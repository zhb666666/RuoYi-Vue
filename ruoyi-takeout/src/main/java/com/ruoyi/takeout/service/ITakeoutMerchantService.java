package com.ruoyi.takeout.service;

import java.util.List;
import com.ruoyi.takeout.domain.TakeoutMerchant;

/**
 * 商家管理Service接口
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
public interface ITakeoutMerchantService 
{
    public TakeoutMerchant selectTakeoutMerchantById(Long id);
    public List<TakeoutMerchant> selectTakeoutMerchantList(TakeoutMerchant takeoutMerchant);
    public int insertTakeoutMerchant(TakeoutMerchant takeoutMerchant);
    public int updateTakeoutMerchant(TakeoutMerchant takeoutMerchant);
    public int deleteTakeoutMerchantByIds(Long[] ids);
    public int deleteTakeoutMerchantById(Long id);
}
