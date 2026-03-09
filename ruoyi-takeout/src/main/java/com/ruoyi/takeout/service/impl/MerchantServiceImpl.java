package com.ruoyi.takeout.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.annotation.DataScope;
import com.ruoyi.takeout.mapper.MerchantMapper;
import com.ruoyi.takeout.domain.Merchant;
import com.ruoyi.takeout.service.IMerchantService;

/**
 * 商家管理Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class MerchantServiceImpl implements IMerchantService 
{
    @Autowired
    private MerchantMapper merchantMapper;

    /**
     * 查询商家管理
     * 
     * @param merchantId 商家管理ID
     * @return 商家管理
     */
    @Override
    public Merchant selectMerchantById(Long merchantId)
    {
        return merchantMapper.selectMerchantById(merchantId);
    }

    /**
     * 查询商家管理列表
     * 
     * @param merchant 商家管理
     * @return 商家管理
     */
    @Override
    @DataScope(merchantAlias = "takeout_merchant")
    public List<Merchant> selectMerchantList(Merchant merchant)
    {
        return merchantMapper.selectMerchantList(merchant);
    }

    /**
     * 新增商家管理
     * 
     * @param merchant 商家管理
     * @return 结果
     */
    @Override
    public int insertMerchant(Merchant merchant)
    {
        merchant.setCreateTime(DateUtils.getNowDate());
        return merchantMapper.insertMerchant(merchant);
    }

    /**
     * 修改商家管理
     * 
     * @param merchant 商家管理
     * @return 结果
     */
    @Override
    public int updateMerchant(Merchant merchant)
    {
        merchant.setUpdateTime(DateUtils.getNowDate());
        return merchantMapper.updateMerchant(merchant);
    }

    /**
     * 批量删除商家管理
     * 
     * @param merchantIds 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteMerchantByIds(Long[] merchantIds)
    {
        return merchantMapper.deleteMerchantByIds(merchantIds);
    }

    /**
     * 删除商家管理信息
     * 
     * @param merchantId 商家管理ID
     * @return 结果
     */
    @Override
    public int deleteMerchantById(Long merchantId)
    {
        return merchantMapper.deleteMerchantById(merchantId);
    }
}
