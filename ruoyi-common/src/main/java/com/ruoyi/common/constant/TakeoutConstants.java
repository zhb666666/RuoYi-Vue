package com.ruoyi.common.constant;

/**
 * 外卖业务常量
 * 
 * @author ruoyi
 */
public class TakeoutConstants
{
    /** 商家状态：待审核 */
    public static final String MERCHANT_STATUS_PENDING = "0";
    /** 商家状态：营业中 */
    public static final String MERCHANT_STATUS_OPEN = "1";
    /** 商家状态：休息 */
    public static final String MERCHANT_STATUS_CLOSED = "2";

    /** 菜品状态：上架 */
    public static final String DISH_STATUS_ON = "0";
    /** 菜品状态：下架 */
    public static final String DISH_STATUS_OFF = "1";

    /** 订单状态：待支付 */
    public static final String ORDER_STATUS_WAIT_PAY = "0";
    /** 订单状态：已支付 */
    public static final String ORDER_STATUS_PAID = "1";
    /** 订单状态：制作中 */
    public static final String ORDER_STATUS_MAKING = "2";
    /** 订单状态：配送中 */
    public static final String ORDER_STATUS_DELIVERING = "3";
    /** 订单状态：已送达 */
    public static final String ORDER_STATUS_ARRIVED = "4";
    /** 订单状态：已取消 */
    public static final String ORDER_STATUS_CANCELLED = "5";
}
