package com.ruoyi.takeout.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 菜品信息对象 takeout_dish
 * 
 * @author ruoyi
 */
public class Dish extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 菜品ID */
    private Long dishId;

    /** 分类ID */
    @Excel(name = "分类ID")
    private Long categoryId;

    /** 商家ID */
    @Excel(name = "商家ID")
    private Long merchantId;

    /** 菜品名称 */
    @Excel(name = "菜品名称")
    private String dishName;

    /** 单价 */
    @Excel(name = "单价")
    private BigDecimal price;

    /** 菜品图片 */
    @Excel(name = "菜品图片")
    private String image;

    /** 库存 */
    @Excel(name = "库存")
    private Integer inventory;

    /** 销量 */
    @Excel(name = "销量")
    private Integer salesVolume;

    /** 菜品状态（0上架 1下架） */
    @Excel(name = "菜品状态", readConverterExp = "0=上架,1=下架")
    private String status;

    public void setDishId(Long dishId) 
    {
        this.dishId = dishId;
    }

    public Long getDishId() 
    {
        return dishId;
    }
    public void setCategoryId(Long categoryId) 
    {
        this.categoryId = categoryId;
    }

    public Long getCategoryId() 
    {
        return categoryId;
    }
    public void setMerchantId(Long merchantId) 
    {
        this.merchantId = merchantId;
    }

    public Long getMerchantId() 
    {
        return merchantId;
    }
    public void setDishName(String dishName) 
    {
        this.dishName = dishName;
    }

    public String getDishName() 
    {
        return dishName;
    }
    public void setPrice(BigDecimal price) 
    {
        this.price = price;
    }

    public BigDecimal getPrice() 
    {
        return price;
    }
    public void setImage(String image) 
    {
        this.image = image;
    }

    public String getImage() 
    {
        return image;
    }
    public void setInventory(Integer inventory) 
    {
        this.inventory = inventory;
    }

    public Integer getInventory() 
    {
        return inventory;
    }
    public void setSalesVolume(Integer salesVolume) 
    {
        this.salesVolume = salesVolume;
    }

    public Integer getSalesVolume() 
    {
        return salesVolume;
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
            .append("dishId", getDishId())
            .append("categoryId", getCategoryId())
            .append("merchantId", getMerchantId())
            .append("dishName", getDishName())
            .append("price", getPrice())
            .append("image", getImage())
            .append("inventory", getInventory())
            .append("salesVolume", getSalesVolume())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
