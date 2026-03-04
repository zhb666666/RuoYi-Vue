package com.ruoyi.takeout.mapper;

import java.util.List;
import com.ruoyi.takeout.domain.TakeoutCoupon;

/**
 * 优惠券Mapper接口
 */
public interface TakeoutCouponMapper 
{
    public TakeoutCoupon selectTakeoutCouponById(Long id);
    public List<TakeoutCoupon> selectTakeoutCouponList(TakeoutCoupon takeoutCoupon);
    public int insertTakeoutCoupon(TakeoutCoupon takeoutCoupon);
    public int updateTakeoutCoupon(TakeoutCoupon takeoutCoupon);
    public int deleteTakeoutCouponById(Long id);
}
