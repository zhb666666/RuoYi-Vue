package com.ruoyi.takeout.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 秒杀活动对象 takeout_seckill
 * 
 * @author ruoyi
 */
public class Seckill extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 秒杀ID */
    private Long seckillId;

    /** 菜品ID */
    @Excel(name = "菜品ID")
    private Long dishId;

    /** 秒杀价格 */
    @Excel(name = "秒杀价格")
    private BigDecimal seckillPrice;

    /** 秒杀库存 */
    @Excel(name = "秒杀库存")
    private Integer stockCount;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 状态（0开启 1关闭） */
    @Excel(name = "状态", readConverterExp = "0=开启,1=关闭")
    private String status;

    public void setSeckillId(Long seckillId) 
    {
        this.seckillId = seckillId;
    }

    public Long getSeckillId() 
    {
        return seckillId;
    }
    public void setDishId(Long dishId) 
    {
        this.dishId = dishId;
    }

    public Long getDishId() 
    {
        return dishId;
    }
    public void setSeckillPrice(BigDecimal seckillPrice) 
    {
        this.seckillPrice = seckillPrice;
    }

    public BigDecimal getSeckillPrice() 
    {
        return seckillPrice;
    }
    public void setStockCount(Integer stockCount) 
    {
        this.stockCount = stockCount;
    }

    public Integer getStockCount() 
    {
        return stockCount;
    }
    public void setStartTime(Date startTime) 
    {
        this.startTime = startTime;
    }

    public Date getStartTime() 
    {
        return startTime;
    }
    public void setEndTime(Date endTime) 
    {
        this.endTime = endTime;
    }

    public Date getEndTime() 
    {
        return endTime;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("seckillId", getSeckillId())
            .append("dishId", getDishId())
            .append("seckillPrice", getSeckillPrice())
            .append("stockCount", getStockCount())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("status", getStatus())
            .toString();
    }
}
