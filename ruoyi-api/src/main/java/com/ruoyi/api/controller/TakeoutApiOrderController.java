package com.ruoyi.api.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.takeout.domain.TakeoutOrder;
import com.ruoyi.takeout.mapper.TakeoutOrderMapper;
import com.ruoyi.common.annotation.Anonymous;

/**
 * 移动端订单接口
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/api/order")
public class TakeoutApiOrderController extends BaseController
{
    @Autowired
    private TakeoutOrderMapper orderMapper;

    /**
     * 下单
     */
    @PostMapping("/create")
    public AjaxResult create(@RequestBody TakeoutOrder order)
    {
        // 实际开发中这里应该从Token中获取MemberId
        // order.setUserId(memberId);
        order.setOrderSn(System.currentTimeMillis() + ""); // 简单生成订单号
        order.setStatus("0"); // 待支付
        orderMapper.insertTakeoutOrder(order);
        if (order.getOrderItemList() != null && order.getOrderItemList().size() > 0) {
            order.getOrderItemList().forEach(item -> item.setOrderId(order.getId()));
            orderMapper.batchTakeoutOrderItem(order.getOrderItemList());
        }
        return AjaxResult.success(order);
    }

    /**
     * 查询我的订单
     */
    @GetMapping("/list")
    public AjaxResult list(Long userId)
    {
        TakeoutOrder order = new TakeoutOrder();
        order.setUserId(userId);
        return AjaxResult.success(orderMapper.selectTakeoutOrderList(order));
    }
}
