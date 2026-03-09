package com.ruoyi.takeout.service;

import java.util.List;
import com.ruoyi.takeout.domain.Merchant;

/**
 * 商家管理Service接口
 * 
 * @author ruoyi
 */
public interface IMerchantService 
{
    /**
     * 查询商家管理
     * 
     * @param merchantId 商家管理ID
     * @return 商家管理
     */
    public Merchant selectMerchantById(Long merchantId);

    /**
     * 查询商家管理列表
     * 
     * @param merchant 商家管理
     * @return 商家管理集合
     */
    public List<Merchant> selectMerchantList(Merchant merchant);

    /**
     * 新增商家管理
     * 
     * @param merchant 商家管理
     * @return 结果
     */
    public int insertMerchant(Merchant merchant);

    /**
     * 修改商家管理
     * 
     * @param merchant 商家管理
     * @return 结果
     */
    public int updateMerchant(Merchant merchant);

    /**
     * 批量删除商家管理
     * 
     * @param merchantIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteMerchantByIds(Long[] merchantIds);

    /**
     * 删除商家管理信息
     * 
     * @param merchantId 商家管理ID
     * @return 结果
     */
    public int deleteMerchantById(Long merchantId);
}
