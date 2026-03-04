package com.ruoyi.api.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.takeout.domain.TakeoutMerchant;
import com.ruoyi.takeout.domain.TakeoutDish;
import com.ruoyi.takeout.domain.TakeoutCategory;
import com.ruoyi.takeout.service.ITakeoutMerchantService;
import com.ruoyi.takeout.mapper.TakeoutDishMapper;
import com.ruoyi.takeout.mapper.TakeoutCategoryMapper;

/**
 * 移动端商家接口
 * 
 * @author ruoyi
 */
@Anonymous
@RestController
@RequestMapping("/api/merchant")
public class TakeoutApiMerchantController extends BaseController
{
    @Autowired
    private ITakeoutMerchantService merchantService;

    @Autowired
    private TakeoutDishMapper dishMapper;

    @Autowired
    private TakeoutCategoryMapper categoryMapper;

    /**
     * 查询商家列表
     */
    @GetMapping("/list")
    public TableDataInfo list(TakeoutMerchant merchant)
    {
        merchant.setStatus("1"); // 只查询营业中的商家
        startPage();
        List<TakeoutMerchant> list = merchantService.selectTakeoutMerchantList(merchant);
        return getDataTable(list);
    }

    /**
     * 获取商家详细信息及菜品分类
     */
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        AjaxResult ajax = AjaxResult.success();
        ajax.put("merchant", merchantService.selectTakeoutMerchantById(id));
        
        TakeoutCategory category = new TakeoutCategory();
        category.setMerchantId(id);
        ajax.put("categories", categoryMapper.selectTakeoutCategoryList(category));
        
        TakeoutDish dish = new TakeoutDish();
        dish.setMerchantId(id);
        dish.setStatus("0"); // 只查询上架菜品
        ajax.put("dishes", dishMapper.selectTakeoutDishList(dish));
        
        return ajax;
    }
}
