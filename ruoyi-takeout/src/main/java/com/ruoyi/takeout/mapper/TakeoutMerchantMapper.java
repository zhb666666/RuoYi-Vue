package com.ruoyi.takeout.mapper;

import java.util.List;
import com.ruoyi.takeout.domain.TakeoutMerchant;

/**
 * 商家管理Mapper接口
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
public interface TakeoutMerchantMapper 
{
    /**
     * 查询商家管理
     * 
     * @param id 商家管理主键
     * @return 商家管理
     */
    public TakeoutMerchant selectTakeoutMerchantById(Long id);

    /**
     * 查询商家管理列表
     * 
     * @param takeoutMerchant 商家管理
     * @return 商家管理集合
     */
    public List<TakeoutMerchant> selectTakeoutMerchantList(TakeoutMerchant takeoutMerchant);

    /**
     * 新增商家管理
     * 
     * @param takeoutMerchant 商家管理
     * @return 结果
     */
    public int insertTakeoutMerchant(TakeoutMerchant takeoutMerchant);

    /**
     * 修改商家管理
     * 
     * @param takeoutMerchant 商家管理
     * @return 结果
     */
    public int updateTakeoutMerchant(TakeoutMerchant takeoutMerchant);

    /**
     * 删除商家管理
     * 
     * @param id 商家管理主键
     * @return 结果
     */
    public int deleteTakeoutMerchantById(Long id);

    /**
     * 批量删除商家管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTakeoutMerchantByIds(Long[] ids);
}
