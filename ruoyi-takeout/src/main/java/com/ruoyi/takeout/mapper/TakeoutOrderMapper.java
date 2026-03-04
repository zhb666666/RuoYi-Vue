package com.ruoyi.takeout.mapper;

import java.util.List;
import com.ruoyi.takeout.domain.TakeoutOrder;
import com.ruoyi.takeout.domain.TakeoutOrderItem;

/**
 * 订单表Mapper接口
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
public interface TakeoutOrderMapper 
{
    public TakeoutOrder selectTakeoutOrderById(Long id);
    public List<TakeoutOrder> selectTakeoutOrderList(TakeoutOrder takeoutOrder);
    public int insertTakeoutOrder(TakeoutOrder takeoutOrder);
    public int updateTakeoutOrder(TakeoutOrder takeoutOrder);
    public int deleteTakeoutOrderById(Long id);
    public int deleteTakeoutOrderByIds(Long[] ids);

    /**
     * 批量新增订单明细
     */
    public int batchTakeoutOrderItem(List<TakeoutOrderItem> takeoutOrderItemList);
    
    /**
     * 通过订单ID删除订单明细
     */
    public int deleteTakeoutOrderItemByOrderId(Long id);
}
