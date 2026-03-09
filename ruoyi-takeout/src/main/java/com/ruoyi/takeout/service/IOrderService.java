package com.ruoyi.takeout.service;

import java.util.List;
import com.ruoyi.takeout.domain.Order;

public interface IOrderService 
{
    public Order selectOrderById(Long orderId);
    public List<Order> selectOrderList(Order order);
    public int insertOrder(Order order);
    public int updateOrder(Order order);
    public int deleteOrderByIds(Long[] orderIds);
    public int deleteOrderById(Long orderId);
}
