package com.ruoyi.takeout.mapper;

import java.util.List;
import com.ruoyi.takeout.domain.Order;
import com.ruoyi.takeout.domain.OrderItem;

public interface OrderMapper 
{
    public Order selectOrderById(Long orderId);
    public List<Order> selectOrderList(Order order);
    public int insertOrder(Order order);
    public int updateOrder(Order order);
    public int deleteOrderById(Long orderId);
    public int deleteOrderByIds(Long[] orderIds);
    
    public int batchOrderItem(List<OrderItem> orderItemList);
    public int deleteOrderItemByOrderId(Long orderId);
}
