package com.ruoyi.takeout.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.annotation.DataScope;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.takeout.mapper.OrderMapper;
import com.ruoyi.takeout.domain.Order;
import com.ruoyi.takeout.domain.OrderItem;
import com.ruoyi.takeout.service.IOrderService;
import java.util.ArrayList;

@Service
public class OrderServiceImpl implements IOrderService 
{
    @Autowired
    private OrderMapper orderMapper;

    @Override
    public Order selectOrderById(Long orderId)
    {
        return orderMapper.selectOrderById(orderId);
    }

    @Override
    @DataScope(merchantAlias = "takeout_order")
    public List<Order> selectOrderList(Order order)
    {
        return orderMapper.selectOrderList(order);
    }

    @Transactional
    @Override
    public int insertOrder(Order order)
    {
        order.setCreateTime(DateUtils.getNowDate());
        int rows = orderMapper.insertOrder(order);
        insertOrderItem(order);
        return rows;
    }

    @Transactional
    @Override
    public int updateOrder(Order order)
    {
        order.setUpdateTime(DateUtils.getNowDate());
        orderMapper.deleteOrderItemByOrderId(order.getOrderId());
        insertOrderItem(order);
        return orderMapper.updateOrder(order);
    }

    @Transactional
    @Override
    public int deleteOrderByIds(Long[] orderIds)
    {
        for (Long orderId : orderIds)
        {
            orderMapper.deleteOrderItemByOrderId(orderId);
        }
        return orderMapper.deleteOrderByIds(orderIds);
    }

    @Transactional
    @Override
    public int deleteOrderById(Long orderId)
    {
        orderMapper.deleteOrderItemByOrderId(orderId);
        return orderMapper.deleteOrderById(orderId);
    }

    /**
     * 新增订单明细信息
     * 
     * @param order 订单对象
     */
    public void insertOrderItem(Order order)
    {
        List<OrderItem> orderItemList = order.getOrderItemList();
        Long orderId = order.getOrderId();
        if (StringUtils.isNotNull(orderItemList))
        {
            List<OrderItem> list = new ArrayList<OrderItem>();
            for (OrderItem orderItem : orderItemList)
            {
                orderItem.setOrderId(orderId);
                list.add(orderItem);
            }
            if (list.size() > 0)
            {
                orderMapper.batchOrderItem(list);
            }
        }
    }
}
